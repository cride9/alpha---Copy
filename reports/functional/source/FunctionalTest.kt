package com.jetgame.tetris

import android.accessibilityservice.AccessibilityService
import android.app.Activity
import android.app.UiAutomation
import android.graphics.Bitmap
import android.graphics.Rect
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SystemClock
import android.view.InputDevice
import android.view.MotionEvent
import android.view.accessibility.AccessibilityNodeInfo
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModelProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry
import androidx.test.runner.lifecycle.Stage
import com.jetgame.tetris.logic.*
import com.jetgame.tetris.logic.GameViewModel.ViewState
import org.junit.After
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.Calendar

/**
 * F-001..F-050 (specification) and F-051..F-054 (additional defect probes).
 *
 * Inputs are real touch events injected through the system input pipeline.
 * Preconditions are set by writing the ViewModel state (grey-box fixture).
 * Each case must run in its own instrumentation process.
 */
@RunWith(AndroidJUnit4::class)
class FunctionalTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val ui: UiAutomation = instrumentation.uiAutomation
    private val context = instrumentation.targetContext
    private lateinit var activity: MainActivity

    private val notes = mutableListOf<String>()
    private val failures = mutableListOf<String>()
    private var caseId = ""
    private var shot = 0

    private enum class Btn(val label: String, val below: Boolean) {
        LEFT("◀", false), RIGHT("▶", false), UP("▲", false), DOWN("▼", false),
        ROTATE("ROTATE", false), SOUNDS("SOUNDS", true), PAUSE("PAUSE/RESUME", true),
        RESET("START/RESET", true)
    }

    private val buttons = mutableMapOf<Btn, Pair<Float, Float>>()

    @Before
    fun launch() {
        // startActivitySync waits for an idle main queue, which the endless clock animations may never give.
        relaunch()
        check("activity launched", resumedActivity() != null)
        sleep(2500)
        locateButtons()
    }

    @After
    fun report() {
        val dir = File(context.filesDir, "evidence").apply { mkdirs() }
        File(dir, "$caseId.txt").writeText(
            (listOf("RESULT: " + if (failures.isEmpty()) "CHECKS_OK" else "CHECKS_FAILED") +
                    notes + failures.map { "FAILED CHECK: $it" }).joinToString("\n")
        )
    }

    // ---------------------------------------------------------------- helpers

    private fun sleep(ms: Long) = SystemClock.sleep(ms)

    private fun case(id: String) {
        caseId = id
    }

    private fun done() {
        if (failures.isNotEmpty()) fail("$caseId: ${failures.joinToString("; ")}")
    }

    private fun note(text: String) {
        notes += text
    }

    private fun check(what: String, ok: Boolean, actual: Any? = null) {
        val line = if (actual == null) what else "$what [observed: $actual]"
        if (ok) note("ok: $line") else failures += line
    }

    private fun screenshot(tag: String) {
        val bitmap = ui.takeScreenshot() ?: return
        val dir = File(context.filesDir, "evidence").apply { mkdirs() }
        shot++
        FileOutputStream(File(dir, "${caseId}_${shot}_$tag.png")).use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
    }

    private fun shell(command: String): String =
        ParcelFileDescriptor.AutoCloseInputStream(ui.executeShellCommand(command))
            .bufferedReader().use { it.readText() }

    private fun nodes(): List<Pair<String, Rect>> {
        val out = mutableListOf<Pair<String, Rect>>()
        fun walk(node: AccessibilityNodeInfo?) {
            if (node == null) return
            node.text?.let {
                val r = Rect()
                node.getBoundsInScreen(r)
                out += it.toString() to r
            }
            for (i in 0 until node.childCount) walk(node.getChild(i))
        }
        walk(ui.rootInActiveWindow)
        return out
    }

    private fun locateButtons() {
        var found = emptyList<Pair<String, Rect>>()
        for (attempt in 0 until 20) {
            found = nodes()
            if (Btn.values().all { b -> found.any { it.first == b.label } }) break
            sleep(500)
        }
        val density = context.resources.displayMetrics.density
        Btn.values().forEach { b ->
            val r = found.firstOrNull { it.first == b.label }?.second ?: return@forEach
            buttons[b] = if (b.below) r.exactCenterX() to r.bottom + 12 * density
            else r.exactCenterX() to r.exactCenterY()
        }
    }

    private fun touch(action: Int, downTime: Long, x: Float, y: Float) {
        val event = MotionEvent.obtain(downTime, SystemClock.uptimeMillis(), action, x, y, 0)
        event.source = InputDevice.SOURCE_TOUCHSCREEN
        ui.injectInputEvent(event, true)
        event.recycle()
    }

    private fun tap(button: Btn, holdMs: Long = 30) {
        val (x, y) = requireNotNull(buttons[button]) { "button $button not found on screen" }
        val t = SystemClock.uptimeMillis()
        touch(MotionEvent.ACTION_DOWN, t, x, y)
        sleep(holdMs)
        touch(MotionEvent.ACTION_UP, t, x, y)
    }

    private fun model(a: Activity = activity) =
        ViewModelProvider(a as MainActivity).get(GameViewModel::class.java)

    private fun state(): ViewState {
        lateinit var s: ViewState
        instrumentation.runOnMainSync { s = model().viewState.value }
        return s
    }

    @Suppress("UNCHECKED_CAST")
    private fun set(s: ViewState) {
        instrumentation.runOnMainSync {
            val field = GameViewModel::class.java.getDeclaredField("_viewState")
            field.isAccessible = true
            (field.get(model()) as MutableState<ViewState>).value = s
        }
    }

    private fun await(timeout: Long = 8000, predicate: (ViewState) -> Boolean): Boolean {
        val end = SystemClock.uptimeMillis() + timeout
        while (SystemClock.uptimeMillis() < end) {
            if (predicate(state())) return true
            sleep(10)
        }
        return false
    }

    /** Returns right after an automatic game tick, so the next one is ~650 ms away. */
    private fun syncToTick() {
        set(running(piece(2, 5, 3)))
        check("fixture sync: automatic tick observed", await { it.spirit.offset.y != 3f })
    }

    private fun fresh(s: ViewState) {
        syncToTick()
        set(s)
        sleep(60)
    }

    private fun piece(type: Int, x: Int, y: Int) = Spirit(SpiritType[type], Offset(x, y))

    private val reserve get() = listOf(piece(3, 5, -1), piece(4, 5, -1))

    private fun running(
        spirit: Spirit = piece(2, 5, 8),
        bricks: List<Brick> = emptyList(),
        score: Int = 0,
        line: Int = 0,
        mute: Boolean = true,
        status: GameStatus = GameStatus.Running
    ) = ViewState(
        bricks = bricks, spirit = spirit, spiritReserve = reserve,
        gameStatus = status, score = score, line = line, isMute = mute
    )

    private fun cells(s: Spirit) = s.location.map { it.x.toInt() to it.y.toInt() }.toSet()
    private fun filled(s: ViewState) = s.bricks.map { it.location.x.toInt() to it.location.y.toInt() }.toSet()
    private fun brick(x: Int, y: Int) = Brick(Offset(x, y))
    private fun rows(k: Int) = Brick.of(0..11, (24 - k)..23).filter { it.location.x != 5f }
    private fun inside(s: Spirit) = cells(s).all { it.first in 0..11 && it.second <= 23 }
    private fun noOverlap(s: ViewState) = cells(s.spirit).none { it in filled(s) }
    private fun describe(s: ViewState) =
        "status=${s.gameStatus} score=${s.score} line=${s.line} level=${s.level} mute=${s.isMute} " +
                "piece=${cells(s.spirit)} bricks=${s.bricks.size}"

    /** Count of SoundPool "started" events logged by the audio service for this process. */
    private fun soundEvents(): List<String> {
        val dump = shell("dumpsys audio")
        val ids = Regex("new player piid:(\\d+) uid/pid:\\d+/${Process.myPid()} ")
            .findAll(dump).map { it.groupValues[1] }.toSet()
        return dump.lines().filter { line ->
            line.contains("event:started") && ids.any { line.contains("piid:$it ") }
        }
    }

    private fun soundsStartedBy(action: () -> Unit): Int {
        val before = soundEvents().toSet()
        action()
        sleep(900)
        return soundEvents().count { it !in before }
    }

    private fun resumedActivity(): Activity? {
        var a: Activity? = null
        instrumentation.runOnMainSync {
            a = ActivityLifecycleMonitorRegistry.getInstance()
                .getActivitiesInStage(Stage.RESUMED).firstOrNull()
        }
        return a
    }

    private fun home() {
        ui.performGlobalAction(AccessibilityService.GLOBAL_ACTION_HOME)
        sleep(1500)
    }

    private fun relaunch() {
        shell("am start -a android.intent.action.MAIN -c android.intent.category.LAUNCHER -f 0x10200000 -n com.jetgame.tetris/.MainActivity")
        val end = SystemClock.uptimeMillis() + 8000
        while (SystemClock.uptimeMillis() < end && resumedActivity() == null) sleep(20)
        resumedActivity()?.let { activity = it as MainActivity }
    }

    private fun moveCase(id: String, button: Btn, dx: Int, dy: Int) {
        case(id)
        fresh(running())
        val before = state()
        screenshot("before")
        syncToTick(); set(running()); sleep(40)
        tap(button)
        sleep(120)
        val after = state()
        screenshot("after")
        val expected = cells(before.spirit).map { it.first + dx to 8 + (it.second - before.spirit.offset.y.toInt()) + dy }.toSet()
        check("one cell move by ($dx,$dy), shape unchanged", cells(after.spirit) == expected, describe(after))
        done()
    }

    private fun lineCase(
        id: String, bricks: List<Brick>, spirit: Spirit, expScore: Int, expLine: Int,
        expLevel: Int, startLine: Int = 0, extra: (ViewState) -> Unit = {}
    ) {
        case(id)
        fresh(running(spirit, bricks, line = startLine, status = GameStatus.Paused))
        screenshot("before")
        note("before: " + describe(state()))
        tap(Btn.PAUSE)
        val settled = await { it.gameStatus == GameStatus.Running && (it.score > 0 || it.line != startLine) }
        sleep(80)
        val s = state()
        screenshot("after")
        check("piece locked and animation finished", settled, describe(s))
        check("score=$expScore", s.score == expScore, s.score)
        check("lines=$expLine", s.line == expLine, s.line)
        check("level=$expLevel", s.level == expLevel, s.level)
        extra(s)
        done()
    }

    // ---------------------------------------------------------------- cases

    @Test fun f001() {
        case("F-001")
        sleep(3000)
        screenshot("start")
        val texts = nodes().map { it.first }.toSet()
        Btn.values().forEach { check("control ${it.label} visible", it.label in texts) }
        check("welcome state", state().gameStatus == GameStatus.Onboard, describe(state()))
        done()
    }

    @Test fun f002() {
        case("F-002")
        tap(Btn.RESET)
        check("Running after Reset", await { it.gameStatus == GameStatus.Running }, describe(state()))
        check("an active piece appears", await(4000) { it.spirit != Spirit.Empty }, describe(state()))
        val y = state().spirit.offset.y
        check("piece falls on the following tick", await(2000) { it.spirit.offset.y > y }, describe(state()))
        check("exactly one 4-cell active piece", cells(state().spirit).size == 4 && state().bricks.isEmpty(), describe(state()))
        screenshot("running")
        done()
    }

    @Test fun f003() {
        case("F-003")
        tap(Btn.RESET)
        await(4000) { it.spirit != Spirit.Empty }
        val s = state()
        screenshot("counters")
        check("score 0, lines 0, level 1", s.score == 0 && s.line == 0 && s.level == 1, describe(s))
        done()
    }

    @Test fun f004() {
        case("F-004")
        fresh(running())
        tap(Btn.PAUSE)
        sleep(150)
        val a = state()
        screenshot("paused")
        sleep(2000)
        val b = state()
        screenshot("after2s")
        check("paused", b.gameStatus == GameStatus.Paused, b.gameStatus)
        check("nothing changes for 2 s", a == b, describe(b))
        done()
    }

    @Test fun f005() {
        case("F-005")
        set(running(score = 24, line = 3, status = GameStatus.Paused))
        sleep(300)
        val a = state()
        screenshot("paused")
        tap(Btn.PAUSE)
        sleep(1600)
        val b = state()
        screenshot("resumed")
        check("running again", b.gameStatus == GameStatus.Running, b.gameStatus)
        check("piece moved down", b.spirit.offset.y > a.spirit.offset.y, describe(b))
        check("score and lines kept", b.score == 24 && b.line == 3, describe(b))
        done()
    }

    @Test fun f006() {
        case("F-006")
        set(running(score = 24, line = 3, status = GameStatus.Paused))
        sleep(300)
        val a = state()
        listOf(Btn.LEFT, Btn.RIGHT, Btn.DOWN, Btn.ROTATE, Btn.UP).forEach { tap(it); sleep(250) }
        sleep(2000)
        val b = state()
        screenshot("after")
        check("paused state completely unchanged by game inputs", a == b, describe(b))
        done()
    }

    private fun resetCase(id: String, status: GameStatus) {
        case(id)
        set(running(bricks = listOf(brick(0, 23), brick(1, 23)), score = 124, line = 21, status = status))
        sleep(300)
        screenshot("before")
        tap(Btn.RESET)
        check("returns to welcome state", await { it.gameStatus == GameStatus.Onboard }, describe(state()))
        sleep(500)
        val s = state()
        screenshot("after")
        check("empty board, score 0, lines 0, level 1",
            s.bricks.isEmpty() && s.score == 0 && s.line == 0 && s.level == 1, describe(s))
        done()
    }

    @Test fun f007() = resetCase("F-007", GameStatus.Running)
    @Test fun f008() = resetCase("F-008", GameStatus.Paused)
    @Test fun f009() = moveCase("F-009", Btn.LEFT, -1, 0)
    @Test fun f010() = moveCase("F-010", Btn.RIGHT, 1, 0)
    @Test fun f011() = moveCase("F-011", Btn.DOWN, 0, 1)

    private fun wallCase(id: String, x: Int, button: Btn) {
        case(id)
        fresh(running(piece(2, x, 5)))
        repeat(3) { tap(button); sleep(90) }
        sleep(100)
        val s = state()
        screenshot("wall")
        check("piece stays at x=$x after three presses", cells(s.spirit).all { it.first == x }, describe(s))
        done()
    }

    @Test fun f012() = wallCase("F-012", 0, Btn.LEFT)
    @Test fun f013() = wallCase("F-013", 11, Btn.RIGHT)

    @Test fun f014() {
        case("F-014")
        val obstacle = listOf(brick(6, 8), brick(6, 9), brick(6, 10), brick(6, 11), brick(6, 12), brick(6, 13))
        fresh(running(bricks = obstacle))
        screenshot("before")
        tap(Btn.RIGHT)
        sleep(120)
        val s = state()
        screenshot("after")
        check("sideways move rejected", cells(s.spirit).all { it.first == 5 }, describe(s))
        check("no overlap, obstacle kept", noOverlap(s) && s.bricks.size == 6, describe(s))
        done()
    }

    @Test fun f015() {
        case("F-015")
        fresh(running(piece(2, 5, 21)))
        tap(Btn.DOWN)
        sleep(100)
        val a = state()
        screenshot("floor")
        check("no cell below y=23", cells(a.spirit).maxOf { it.second } == 23, describe(a))
        check("next tick locks the piece and brings the next one",
            await(2000) { it.bricks.size == 4 && it.score == 12 }, describe(state()))
        screenshot("locked")
        done()
    }

    @Test fun f016() {
        case("F-016")
        fresh(running(piece(2, 5, 21), rows(1), status = GameStatus.Paused))
        tap(Btn.PAUSE)
        check("line clearing animation started", await { it.gameStatus == GameStatus.LineClearing }, describe(state()))
        // drops go first: a drop sent after the animation would legitimately lock the next piece and score 12 more
        var during = 0
        val taps = List(5) { Btn.UP } + List(5) { Btn.ROTATE } + List(5) { if (it % 2 == 0) Btn.LEFT else Btn.RIGHT }
        var dropsDuring = 0
        taps.forEach {
            if (state().gameStatus == GameStatus.LineClearing) {
                during++
                if (it == Btn.UP) dropsDuring++
            }
            tap(it, 5)
        }
        check("all 5 drops were sent during the animation", dropsDuring == 5, dropsDuring)
        note("taps sent while LineClearing: $during of 15 (5 move, 5 rotate, 5 drop)")
        check("inputs were sent during the animation", during > 0, during)
        // generous settle time: the 5 x 100 ms animation must be over long before this
        val settled = await(6000) { it.gameStatus == GameStatus.Running && it.line == 1 }
        note("settled within 6 s: $settled")
        sleep(300)
        val s = state()
        screenshot("after")
        check("exactly one line, 112 points", s.line == 1 && s.score == 112, describe(s))
        check("no overlap and still playing", noOverlap(s) && s.gameStatus == GameStatus.Running, describe(s))
        done()
    }

    @Test fun f017() {
        case("F-017")
        fresh(running())
        screenshot("before")
        tap(Btn.ROTATE)
        sleep(150)
        val s = state()
        screenshot("after")
        val c = cells(s.spirit)
        check("I turns horizontal with 4 cells inside the board",
            c.size == 4 && c.map { it.second }.toSet().size == 1 && inside(s.spirit), describe(s))
        done()
    }

    private fun fourRotations(type: Int, label: String) {
        // Fixture is paused/resumed around each press so gravity cannot disturb the geometry.
        var current = piece(type, 5, 8)
        val original = current
        repeat(4) { i ->
            syncToTick()
            set(running(current)); sleep(40)
            tap(Btn.ROTATE)
            sleep(120)
            val s = state()
            set(s.copy(gameStatus = GameStatus.Paused))
            sleep(250)
            screenshot("$label-rot${i + 1}")
            check("$label rotation ${i + 1}: 4 distinct cells inside board",
                cells(s.spirit).size == 4 && inside(s.spirit), cells(s.spirit))
            check("$label rotation ${i + 1}: no separate y shift", s.spirit.offset.y == 8f, s.spirit.offset)
            // remove any gravity step so that only the rotation effect is compared
            current = s.spirit.copy(offset = Offset(s.spirit.offset.x.toInt(), 8))
        }
        check("$label: original orientation and x origin after 4 rotations",
            cells(current) == cells(original), cells(current))
    }

    @Test fun f018() {
        case("F-018")
        fourRotations(3, "T")
        done()
    }

    private fun rotateAt(id: String, spirit: Spirit, bricks: List<Brick> = emptyList(), assert: (Spirit, ViewState) -> Unit) {
        case(id)
        fresh(running(spirit, bricks))
        screenshot("before")
        tap(Btn.ROTATE)
        sleep(130)
        val s = state()
        screenshot("after")
        assert(spirit, s)
        check("inside the board", inside(s.spirit), describe(s))
        check("no overlap with locked cells", noOverlap(s) && s.bricks.size == bricks.size, describe(s))
        done()
    }

    @Test fun f019() = rotateAt("F-019", piece(2, 0, 8)) { o, s -> note("piece ${cells(o)} -> ${cells(s.spirit)}") }
    @Test fun f020() = rotateAt("F-020", piece(2, 11, 8)) { o, s -> note("piece ${cells(o)} -> ${cells(s.spirit)}") }
    @Test fun f021() = rotateAt("F-021", piece(2, 5, 23).rotate()) { o, s -> note("piece ${cells(o)} -> ${cells(s.spirit)}") }

    @Test fun f022() {
        val t = piece(3, 5, 8)
        val target = (t.rotate().location.map { it.x.toInt() to it.y.toInt() }.toSet() -
                t.location.map { it.x.toInt() to it.y.toInt() }.toSet()).first()
        rotateAt("F-022", t, listOf(brick(target.first, target.second))) { o, s ->
            check("colliding rotation rejected", cells(s.spirit).map { it.first }.toSet() == cells(o).map { it.first }.toSet() &&
                    s.spirit.shape == o.shape, describe(s))
        }
    }

    @Test fun f023() {
        case("F-023")
        listOf("Z", "S", "I", "T", "O", "L", "J").forEachIndexed { i, name -> fourRotations(i, name) }
        done()
    }

    private fun dropCase(id: String, bricks: List<Brick>, bottom: Int) {
        case(id)
        fresh(running(bricks = bricks))
        screenshot("before")
        tap(Btn.UP)
        sleep(120)
        val s = state()
        screenshot("after")
        check("lowest active cell is y=$bottom", cells(s.spirit).maxOf { it.second } == bottom, describe(s))
        check("no overlap", noOverlap(s) && s.bricks.size == bricks.size, describe(s))
        done()
    }

    @Test fun f024() = dropCase("F-024", emptyList(), 23)
    @Test fun f025() = dropCase("F-025", listOf(brick(5, 20)), 19)

    @Test fun f026() {
        case("F-026")
        fresh(running(piece(2, 5, 21)))
        repeat(3) { tap(Btn.UP) }
        await(2500) { it.score > 0 }
        val s = state()
        screenshot("after")
        check("piece counted exactly once (12 points, 4 locked cells)", s.score == 12 && s.bricks.size == 4, describe(s))
        done()
    }

    @Test fun f027() {
        case("F-027")
        set(running(piece(2, 5, 17)))
        val seen = mutableListOf<Int>()
        val end = SystemClock.uptimeMillis() + 6000
        while (SystemClock.uptimeMillis() < end) {
            val sample = state()
            if (sample.score != 0) break
            val y = sample.spirit.offset.y.toInt()
            if (seen.lastOrNull() != y) seen += y
            sleep(20)
        }
        val s = state()
        screenshot("locked")
        check("falls step by step to the floor", seen == seen.sorted() && seen.last() == 21, seen)
        check("locks and next piece arrives", s.bricks.size == 4 && s.score == 12 && s.spirit.shape == SpiritType[3], describe(s))
        done()
    }

    @Test fun f028() {
        case("F-028")
        fresh(running(piece(2, 5, 21)))
        screenshot("next-before")
        check("next piece appears and reserve advances",
            await(2500) { it.score == 12 }, describe(state()))
        val s = state()
        screenshot("next-after")
        check("T enters the board", s.spirit.shape == SpiritType[3], s.spirit.shape)
        check("Next advances to O", s.spiritNext.shape == SpiritType[4], s.spiritNext.shape)
        done()
    }

    @Test fun f029() = lineCase("F-029", rows(1), piece(2, 5, 21), 112, 1, 1)
    @Test fun f030() = lineCase("F-030", rows(2), piece(2, 5, 21), 312, 2, 1)
    @Test fun f031() = lineCase("F-031", rows(3), piece(2, 5, 21), 712, 3, 1)
    @Test fun f032() = lineCase("F-032", rows(4), piece(2, 5, 21), 1512, 4, 1)

    @Test fun f033() = lineCase("F-033", rows(1).filterNot { it.location.x == 6f }, piece(2, 5, 21), 12, 0, 1) {
        check("gap at (6,23) preserved", (6 to 23) !in filled(it) && (0 to 23) in filled(it), filled(it).size)
    }

    @Test fun f034() = lineCase(
        "F-034",
        Brick.of(0..11, 20..20).filter { it.location.x != 5f } + brick(5, 21) + brick(4, 10) + brick(4, 22),
        piece(2, 5, 18), 112, 1, 1
    ) {
        check("(4,10) moved to (4,11)", (4 to 11) in filled(it) && (4 to 10) !in filled(it), filled(it))
        check("(4,22) stayed", (4 to 22) in filled(it), filled(it))
    }

    @Test fun f035() = lineCase("F-035", emptyList(), piece(2, 5, 21), 12, 0, 1)
    @Test fun f036() = lineCase("F-036", rows(1), piece(2, 5, 21), 112, 20, 2, startLine = 19)
    @Test fun f037() = lineCase("F-037", rows(1), piece(2, 5, 21), 112, 40, 3, startLine = 39)

    @Test fun f038() {
        case("F-038")
        set(running(line = 179, status = GameStatus.Paused)); sleep(200)
        check("179 lines is level 9", state().level == 9, state().level)
        fresh(running(piece(2, 5, 21), rows(1), line = 179))
        await { it.line == 180 && it.gameStatus == GameStatus.Running }
        sleep(150)
        check("180 lines is level 10", state().line == 180 && state().level == 10, describe(state()))
        screenshot("180")
        set(running(line = 200, status = GameStatus.Paused)); sleep(400)
        screenshot("200")
        check("200 lines stays level 10", state().level == 10, state().level)
        done()
    }

    private fun medianTick(line: Int): Long {
        set(running(piece(2, 5, 1), line = line))
        val times = mutableListOf<Long>()
        var last = 1f
        val end = SystemClock.uptimeMillis() + 15000
        while (times.size < 13 && SystemClock.uptimeMillis() < end) {
            val y = state().spirit.offset.y
            if (y != last) {
                times += SystemClock.uptimeMillis()
                last = y
            }
            sleep(5)
        }
        val intervals = times.zipWithNext { a, b -> b - a }.drop(1)
        note("lines=$line level=${state().level} tick intervals ms: $intervals")
        return intervals.sorted()[intervals.size / 2]
    }

    @Test fun f039() {
        case("F-039")
        // tolerance fixed before measurement: +/- 40 ms on the median
        val l1 = medianTick(0)
        val l2 = medianTick(20)
        val l10 = medianTick(200)
        screenshot("level10")
        check("level 1 median 650+-40 ms", l1 in 610..690, l1)
        check("level 2 median 595+-40 ms", l2 in 555..635, l2)
        check("level 10 median 155+-40 ms", l10 in 115..195, l10)
        done()
    }

    @Test fun f040() {
        case("F-040")
        set(running(line = 200, status = GameStatus.Paused))
        sleep(600)
        screenshot("level10")
        val all = nodes()
        val label = all.first { it.first == "Level" }.second
        val next = all.first { it.first == "Next" }.second
        val digits = all.filter { it.second.top >= label.bottom - 2 && it.second.bottom <= next.top + 2 }
        note("level row nodes: " + digits.joinToString { "${it.first}@${it.second.toShortString()}" })
        val one = digits.filter { it.first == "1" }
        val zero = digits.filter { it.first == "0" }
        val screen = context.resources.displayMetrics.widthPixels
        check("both digits of 10 shown with non-zero size inside the screen",
            one.isNotEmpty() && zero.isNotEmpty() &&
                    (one + zero).all { it.second.width() > 0 && it.second.right <= screen })
        done()
    }

    @Test fun f041() {
        case("F-041")
        fresh(running(mute = false))
        val move = soundsStartedBy { tap(Btn.LEFT) }
        syncToTick(); set(running(mute = false)); sleep(40)
        val rotate = soundsStartedBy { tap(Btn.ROTATE) }
        syncToTick(); set(running(mute = false)); sleep(40)
        val drop = soundsStartedBy { tap(Btn.UP) }
        set(running(piece(2, 5, 21), rows(1), mute = false))
        val clear = soundsStartedBy { await { it.line == 1 } }
        note("mixer, music stream: " + shell("dumpsys audio").substringAfter("- STREAM_MUSIC:").lines().take(7)
            .joinToString(" | ") { it.trim() })
        check("move starts a sound", move > 0, move)
        check("rotate starts a sound", rotate > 0, rotate)
        check("drop starts a sound", drop > 0, drop)
        check("line clear starts a sound", clear > 0, clear)
        done()
    }

    @Test fun f042() {
        case("F-042")
        fresh(running(mute = false))
        val audible = soundsStartedBy { tap(Btn.LEFT) }
        tap(Btn.SOUNDS)
        sleep(900)
        check("mute indicator state on", state().isMute, describe(state()))
        screenshot("muted")
        syncToTick(); set(running(mute = true)); sleep(40)
        val muted = soundsStartedBy { tap(Btn.LEFT); sleep(200); tap(Btn.ROTATE) }
        note("sound starts before mute: $audible")
        check("no new sound while muted", muted == 0, muted)
        done()
    }

    @Test fun f043() {
        case("F-043")
        fresh(running(mute = true))
        tap(Btn.SOUNDS)
        sleep(300)
        check("mute switched off", !state().isMute, describe(state()))
        screenshot("unmuted")
        syncToTick(); set(running(mute = false)); sleep(40)
        val n = soundsStartedBy { tap(Btn.LEFT); sleep(300); tap(Btn.ROTATE) }
        check("sounds start again", n > 0, n)
        done()
    }

    @Test fun f044() {
        case("F-044")
        set(running(bricks = listOf(brick(0, 23)), score = 12, mute = true))
        sleep(200)
        val n = soundsStartedBy {
            tap(Btn.RESET)
            await { it.gameStatus == GameStatus.Onboard }
            tap(Btn.RESET)
            await(4000) { it.gameStatus == GameStatus.Running && it.spirit != Spirit.Empty }
            tap(Btn.LEFT)
        }
        check("mute survives reset and new game", state().isMute, describe(state()))
        check("no sound at all while muted", n == 0, n)
        done()
    }

    @Test fun f045() {
        case("F-045")
        fresh(running(bricks = listOf(brick(0, 23)), score = 36, line = 2))
        val before = state()
        home()
        screenshot("home")
        sleep(3000)
        val away = state()
        relaunch()
        val back = state()
        screenshot("back")
        check("same activity instance returned", resumedActivity() === activity)
        check("paused while in background", away.gameStatus == GameStatus.Paused, away.gameStatus)
        check("no progress during 3 s in background; board and score kept",
            back.score == 36 && back.line == 2 && back.bricks == before.bricks &&
                    back.spirit.offset.y - away.spirit.offset.y <= 1, describe(back))
        done()
    }

    @Test fun f046() {
        case("F-046")
        fresh(running(piece(2, 5, 3), listOf(Brick(Offset(0, 23))), score = 36, line = 2))
        val before = state()
        home()
        sleep(1500)
        relaunch()
        val a = state()
        check("same board, shape and column as before Home",
            a.bricks == before.bricks && a.spirit.shape == before.spirit.shape &&
                    a.spirit.offset.x == before.spirit.offset.x && a.spirit.offset.y - before.spirit.offset.y in 0f..2f,
            "before=${describe(before)} after=${describe(a)}")
        sleep(1500)
        val b = state()
        screenshot("resumed")
        check("continues automatically", b.gameStatus == GameStatus.Running && b.spirit.offset.y > a.spirit.offset.y, describe(b))
        check("state preserved", b.score == 36 && b.line == 2, describe(b))
        done()
    }

    @Test fun f047() {
        case("F-047")
        val pid = Process.myPid()
        fresh(running(mute = false))
        val first = soundsStartedBy { tap(Btn.LEFT) }
        val old = activity
        ui.performGlobalAction(AccessibilityService.GLOBAL_ACTION_BACK)
        sleep(2500)
        note("activity destroyed by Back: ${old.isDestroyed}")
        relaunch()
        sleep(1500)
        note("same process: ${pid == Process.myPid()}, new activity instance: ${activity !== old}")
        fresh(running(mute = false))
        val second = soundsStartedBy { tap(Btn.LEFT); sleep(200); tap(Btn.ROTATE) }
        screenshot("reopened")
        note("sound starts before Back: $first")
        check("app works after reopening", state().gameStatus == GameStatus.Running, describe(state()))
        check("sound still plays after reopening", second > 0, second)
        done()
    }

    private fun fullBoard() = Brick.of(1..11, 0..23)

    @Test fun f048() {
        case("F-048")
        set(running(piece(2, 5, -1), fullBoard()))
        // the screen clearing animation is nominally ~2.5 s
        val started = SystemClock.uptimeMillis()
        val reached = await(20000) { it.gameStatus == GameStatus.GameOver }
        note("waited ${SystemClock.uptimeMillis() - started} ms for GameOver")
        check("GameOver reached within 20 s", reached, describe(state()))
        sleep(600)
        val a = state()
        screenshot("gameover")
        listOf(Btn.LEFT, Btn.RIGHT, Btn.ROTATE, Btn.UP, Btn.PAUSE).forEach { tap(it); sleep(200) }
        sleep(800)
        check("game inputs do not continue the finished game", state() == a, describe(state()))
        done()
    }

    @Test fun f049() {
        case("F-049")
        set(running(piece(2, 5, -1), fullBoard(), score = 500, line = 25))
        check("precondition: GameOver reached", await(20000) { it.gameStatus == GameStatus.GameOver }, describe(state()))
        sleep(600)
        tap(Btn.RESET)
        check("new game running with a piece", await(4000) { it.gameStatus == GameStatus.Running && it.spirit != Spirit.Empty }, describe(state()))
        val s = state()
        check("new piece falls into view", await(6000) { it.spirit.offset.y >= 3 }, describe(state()))
        sleep(100)
        screenshot("newgame")
        check("clean game: score 0, lines 0, level 1, no old blocks",
            s.score == 0 && s.line == 0 && s.level == 1 && s.bricks.isEmpty(), describe(s))
        done()
    }

    private fun displayedClock(): Pair<Int, Int> {
        val all = nodes()
        val top = all.first { it.first == "Next" }.second.bottom
        val bottom = all.first { it.first == "SOUNDS" }.second.top
        val glyphs = all.filter { it.second.top > top && it.second.bottom < bottom && it.first.length == 1 && it.first[0].isDigit() }
        note("clock row glyphs: ${glyphs.map { it.first }}")
        // a background "8" shares its place with the value and is only sometimes listed; any other glyph there is the value
        val d = glyphs.groupBy { it.second.left }.toSortedMap().values
            .map { at -> at.firstOrNull { it.first != "8" }?.first ?: "8" }
        check("clock row has 4 digit positions", d.size == 4, d)
        return (d[0] + d[1]).toInt() to (d[2] + d[3]).toInt()
    }

    @Test fun f050() {
        case("F-050")
        fun now() = Calendar.getInstance().let { it.get(Calendar.HOUR_OF_DAY) to it.get(Calendar.MINUTE) }
        note("device time zone: ${java.util.TimeZone.getDefault().id}")
        val shown = displayedClock()
        screenshot("before")
        check("clock matches device time", shown == now(), "$shown vs ${now()}")
        val minute = now().second
        val end = SystemClock.uptimeMillis() + 75000
        while (now().second == minute && SystemClock.uptimeMillis() < end) sleep(100)
        sleep(2000)
        ui.serviceInfo = ui.serviceInfo // re-setting the service info clears the cached accessibility tree
        val after = displayedClock()
        screenshot("after")
        check("clock updated within 2 s of the minute change", after == now(), "$after vs ${now()}")
        done()
    }

    // ---------------------------------------------------------------- additional probes

    /** CPU time (clock ticks) of each coroutine Dispatchers.Default thread of this process. */
    private fun workerTicks(): Map<String, Long> =
        File("/proc/self/task").listFiles()!!.mapNotNull { task ->
            val stat = runCatching { File(task, "stat").readText() }.getOrNull() ?: return@mapNotNull null
            if (!stat.substringAfter('(').substringBeforeLast(')').startsWith("DefaultDispatch")) return@mapNotNull null
            val f = stat.substringAfterLast(')').trim().split(' ')
            task.name to f[11].toLong() + f[12].toLong()
        }.toMap()

    private fun busiestWorker(ms: Long): Long {
        val before = workerTicks()
        sleep(ms)
        return workerTicks().map { it.value - (before[it.key] ?: 0L) }.maxOrNull() ?: 0L
    }

    @Test fun f051() {
        case("F-051")
        val idle = busiestWorker(3000)
        tap(Btn.RESET)
        await(2000) { it.gameStatus == GameStatus.Running }
        check("fixture: Drop pressed while no piece is active yet", state().spirit == Spirit.Empty, describe(state()))
        tap(Btn.UP)
        sleep(3000)
        val busy = busiestWorker(3000)
        note("busiest Default worker, CPU ticks in 3 s (300 = one fully used core): idle=$idle, after early Drop=$busy")
        screenshot("after")
        check("early Drop does not leave a busy loop behind", busy < idle + 100, "idle=$idle busy=$busy")
        done()
    }

    @Test fun f052() {
        case("F-052")
        var frozen = false
        repeat(12) { attempt ->
            if (frozen) return@repeat
            set(ViewState(gameStatus = GameStatus.Running, isMute = true))
            tap(Btn.UP)
            sleep(150)
            set(running(piece(2, 5, 3)))
            if (!await(3000) { it.spirit.offset.y != 3f }) {
                frozen = true
                note("game stopped ticking after ${attempt + 1} early Drop presses; cores=${Runtime.getRuntime().availableProcessors()}")
            }
        }
        screenshot("after")
        check("game keeps running after repeated early Drop presses", !frozen)
        done()
    }

    @Test fun f053() {
        case("F-053")
        set(running(status = GameStatus.Paused)); sleep(300)
        home()
        relaunch()
        sleep(800)
        screenshot("back")
        check("a game paused by the player stays paused after returning", state().gameStatus == GameStatus.Paused, state().gameStatus)
        done()
    }

    @Test fun f054() {
        case("F-054")
        fresh(running(bricks = listOf(brick(0, 23)), score = 36, line = 2, mute = false))
        val first = soundsStartedBy { tap(Btn.LEFT) }
        val old = activity
        ui.setRotation(UiAutomation.ROTATION_FREEZE_90)
        sleep(3000)
        screenshot("landscape")
        val landscape = nodes().filter { n -> Btn.values().any { it.label == n.first } }
        val h = context.resources.displayMetrics.let { minOf(it.widthPixels, it.heightPixels) }
        val visible = landscape.count { it.second.height() > 0 && it.second.bottom <= h }
        ui.setRotation(UiAutomation.ROTATION_FREEZE_0)
        sleep(3000)
        resumedActivity()?.let { activity = it as MainActivity }
        locateButtons()
        val kept = state()
        note("activity recreated: ${activity !== old}")
        fresh(running(mute = false))
        val second = soundsStartedBy { tap(Btn.LEFT); sleep(200); tap(Btn.ROTATE) }
        screenshot("portrait")
        note("sound starts before rotation: $first")
        check("score and board survive rotation", kept.score == 36 && kept.line == 2 && kept.bricks.size >= 1, describe(kept))
        check("all 8 control labels fully visible in landscape", visible == 8, visible)
        check("sound still plays after rotation", second > 0, second)
        done()
    }

    @Test fun f055() {
        case("F-055")
        var stuckAt = 0
        val rounds = 25
        for (round in 1..rounds) {
            set(running(piece(2, 5, 21), rows(1)))
            if (!await { it.gameStatus == GameStatus.LineClearing }) continue
            // the player keeps the left arrow held while the cleared line is blinking
            val (x, y) = buttons.getValue(Btn.LEFT)
            val t = SystemClock.uptimeMillis()
            touch(MotionEvent.ACTION_DOWN, t, x, y)
            sleep(1200)
            touch(MotionEvent.ACTION_UP, t, x, y)
            if (!await(4000) { it.gameStatus == GameStatus.Running }) {
                stuckAt = round
                note("round $round stuck: " + describe(state()))
                break
            }
        }
        screenshot("after")
        note("rounds attempted: $rounds")
        check("holding an arrow during line clearing never freezes the game in the animation state", stuckAt == 0, stuckAt)
        done()
    }

    @Test fun f056() {
        case("F-056")
        fresh(running(piece(2, 5, 21), rows(1), status = GameStatus.Paused))
        tap(Btn.PAUSE)
        check("line clearing animation started", await { it.gameStatus == GameStatus.LineClearing }, describe(state()))
        ui.performGlobalAction(AccessibilityService.GLOBAL_ACTION_HOME)
        sleep(2000)
        val a = state()
        sleep(3000)
        val b = state()
        screenshot("home")
        note("2 s after Home: ${describe(a)}")
        note("5 s after Home: ${describe(b)}")
        check("game is paused when the app goes to background during line clearing",
            b.gameStatus == GameStatus.Paused && a.spirit == b.spirit, describe(b))
        done()
    }

    /** Grey-box probe: two actions dispatched back to back must both take effect. */
    @Test fun f057() {
        case("F-057")
        val attempts = 200
        var lost = 0
        repeat(attempts) {
            set(running(piece(2, 5, 8), status = GameStatus.Paused))
            instrumentation.runOnMainSync {
                model().dispatch(Action.Resume)
                model().dispatch(Action.Mute)
            }
            sleep(40)
            val s = state()
            if (!(s.gameStatus == GameStatus.Running && !s.isMute)) lost++
        }
        note("lost updates: $lost of $attempts (direct ViewModel dispatch, not a touch input)")
        check("both back-to-back actions are applied", lost == 0, lost)
        done()
    }

    /** Appearance probe: screenshot under the system settings chosen by the host. */
    @Test fun f058() {
        case("F-058")
        set(running(score = 1204, line = 12, status = GameStatus.Paused))
        sleep(800)
        screenshot("appearance")
    }
}
