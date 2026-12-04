# Compose Tetris – Első statikus elemzési riport

**Azonosító:** ALPHA-TETRIS-SA-003 · **Verzió:** 2.0 · **Dátum:** 2026.12.04.

**Állapot:** M3. Lint és Detekt eredmények (2026.11.01.), tíz eszköztalálat értékelése (M2), és **tizenegy súlyos szabálysértés részletes elemzése** (M3, lásd a külön fejezetet). A Lint 2026.12.04-i ismétlése 24 warningot adott: a különbség a hozzáadott `androidx.test:runner` tesztfüggőség verziójelzése, hiba (error) nincs; [XML](../reports/regression-20261204/lint-results-debug.xml). Követés: [#4](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/4). A termékkódot nem javítottuk.

**Teljes, kitöltött találatlista:** [124 eszközjelzés forráshellyel és üzenettel](../reports/static/findings.md). A jelzések darabszáma nem igazolt hibaszám.

## Hatókör és reprodukálás

Upstream: `vitaviva/compose-tetris`, commit `234416c455cd0b5524b7f2a7e91aaa9f6206457a`. A vizsgált forrás a helyi GitHub-checkout és a tesztekkel kiegészített munkapéldány; a GitLabon csak a dokumentáció és a mérési eredmények szerepelnek. Az eredeti `app/src/main` forrásai és erőforrásai változatlanok; a build tesztfüggőségekkel egészül ki. A pontos forrásazonosítás a [környezeti leírásban](Compose_Tetris_Kornyezet.md) található.

Lint 7.1.2: `:app:lintDebug`, a debug variáns Kotlin/manifest/erőforrás és build-konfiguráció vizsgálata. Detekt CLI 1.23.8: csak `app/src/main/java`, alapkonfigurációra épített szabálykészlet, **classpath és típusfeloldás nélkül**. A tesztkód, generált kód, külső könyvtárimplementáció nem része a Detekt-hatókörnek. Az ilyen futás típusfeloldást igénylő szabályai nem tekinthetők lefedettnek.

```powershell
# A helyi alkalmazásprojektből:
.\gradlew.bat :app:lintDebug --rerun-tasks
java -jar .tools/detekt-cli-1.23.8-all.jar --input app/src/main/java --build-upon-default-config --report xml:reports/static/detekt.xml --report html:reports/static/detekt.html --report txt:reports/static/detekt.txt --base-path .
```

A Lint sikeresen lefutott (exit 0); a Detekt exit **2** értéke a 101 súlyozott találat miatt elért hibaküszöböt jelzi. A Detekt létrehozta a riportokat, nem konfigurációs hibán állt meg.

**Detekt-kalibráció (2026.11.01-jén megismételve):** azonos beállítással a szándékosan hibás lokális kontrollmintában a nem használt privát függvényt és a konstans-visszaadást jelzi; a negatív lokális kontrollon nincs jelzés. Pozitív exit 2, negatív exit 0; [pozitív XML](../reports/static/calibration-positive.xml), [negatív XML](../reports/static/calibration-negative.xml), [napló](../reports/environment/detekt-calibration.log). Ez az AST-alapú szabályok alapműködését igazolja, nem minden szabályt és nem a típusfeloldást. Reprodukálás: a fenti Detekt-parancs `--input` értékét cseréld `tools/calibration/positive` vagy `tools/calibration/negative` értékre, a riportnak pedig külön fájlnevet adj. A Lint külön pozitív/negatív kontrollja nem készült el.

## Nyers statisztika

| Lint-szabály | Találatok |
|---|---:|
| GradleDependency | 12 |
| UnusedResources | 7 |
| RedundantLabel | 1 |
| ModifierParameter | 1 |
| IconLauncherShape | 1 |
| IconLocation | 1 |
| **Összesen** | **23 warning, 0 error** |

| Detekt-szabály | Találatok |
|---|---:|
| MagicNumber | 52 |
| FunctionNaming | 14 |
| NewLineAtEndOfFile | 13 |
| LongMethod | 4 |
| ForEachOnRange | 4 |
| WildcardImport | 4 |
| TopLevelPropertyNaming | 3 |
| VariableNaming | 3 |
| CyclomaticComplexMethod | 1 |
| LongParameterList | 1 |
| ImplicitDefaultLocale | 1 |
| UnusedPrivateMember | 1 |
| **Összesen** | **101** |

A 124 jelzés az eszközkimenetek összege; ismétlődő és egymást átfedő problémákat is tartalmaz. A Lint távoli függőségi metaadataitól függő frissítési javaslatok idővel változhatnak; ezek nem automatikus biztonsági sebezhetőségi bizonyítékok. A nyers riportban ajánlott könyvtárverziókat nem vezettük át a régi Kotlin/Compose/AGP stack kompatibilitásvizsgálata nélkül.

Nyers [Lint XML](../reports/static/lint-results-debug.xml), [Lint HTML](../reports/static/lint-results-debug.html), [Detekt XML](../reports/static/detekt.xml), [Detekt HTML](../reports/static/detekt.html), [Detekt szöveg](../reports/static/detekt.txt), [futtatási napló](../reports/environment/detekt-run.log).

## Tíz kiválasztott eszköztalálat részletes értékelése

A súlyosság a termékre gyakorolt hatás előzetes becslése, nem az eszköz prioritásszáma. A javítási órák javaslatok, nem elvégzett munka. A többi találat egyenkénti triázsa nem készült el (eltérés a teszttervtől).

### SA-001 – Összetett állapotcsökkentő

**Hely:** `logic/GameViewModel.kt:26`, Detekt `CyclomaticComplexMethod` (35/15), kapcsolódó `LongMethod` (129/60). **Minősítés:** valódi karbantarthatósági probléma; közepes, a játékállapot-kezelés miatt kiemelt prioritás. A mozgás, animáció, pontozás és hang egy metódusba kerül. A sok ág növeli a hibás állapotátmenet kockázatát, de önmagában nem bizonyít hibás futást. **Javaslat:** műveletenként tiszta állapotátmenetekre bontás, mellékhatások külön kezelése, meglévő 22 integrációs ellenőrzés megtartása. **Becslés:** 6 óra + regresszió. A két szabály egy problémakör, nem két független súlyos hiba.

### SA-002 – Hosszú felületépítő

**Hely:** `ui/GameBody.kt:37`, Detekt `LongMethod` (170/60). **Minősítés:** valódi szerkezeti jelzés, alacsony/közepes. A Compose deklaratív felépítése indokol hosszabb metódust, ezért a nyers küszöbtúllépés nem súlyos termékhiba. A kijelző és vezérlőegységek együtt változnak, a kis kijelzőn történő ellenőrzés nehéz. **Javaslat:** képernyő, iránygombok és beállításgombok elkülönített composable-jei. **Becslés:** 2 óra + vizuális ellenőrzés mindkét eszközön.

### SA-003 – Hosszú ikonkirajzolás

**Hely:** `ui/AppIcon.kt:30`, Detekt `LongMethod` (80/60). **Minősítés:** szándékos rajzolási kód, alacsony; súlyos szabálysértésként nem elszámolható. A hossz oka a grafika koordinátáinak leírása. **Javaslat:** csak olvashatósági igény esetén alakzatonként helper; a képet referencia-preview-hoz hasonlítani. **Becslés:** 1 óra; javítása nem előzi meg a logikai hibákat.

### SA-004 – Esemény- és ismétléskezelés egy komponensben

**Hely:** `ui/GameButton.kt:39`, Detekt `LongMethod` (73/60). **Minősítés:** valódi szerkezeti probléma, közepes. A touch-esemény, ripple és ismétlő coroutine együtt él; a ticker életciklusa emiatt nehezen áttekinthető. Az esetleges erőforrásproblémát külön MA-005 jelöli, nem a hossz küszöbe igazolja. **Javaslat:** ismétlő Job külön kezelése, DOWN/UP/CANCEL/dispose utak tesztjei. **Becslés:** 3 óra + eszközös ellenőrzés.

### SA-005 – Sok scoreboard paraméter

**Hely:** `ui/GameScreen.kt:116`, Detekt `LongParameterList` (8/6). **Minősítés:** kontextusfüggő, alacsony. A nyolc érték a kijelző természetes bemenete; név szerinti hívások csökkentik az összecserélés esélyét. **Javaslat:** külön megjelenítési állapotobjektum, ha a felület tovább bővül; a teljes ViewModel átadása kerülendő. **Becslés:** 1 óra. Nem igazolt működési hiba.

### SA-006 – Területi beállítás implicit használata

**Hely:** `ui/LedNumber.kt:119`, Detekt `ImplicitDefaultLocale`. **Minősítés:** valódi hordozhatósági kockázat, közepes; eszközön még nem reprodukált. A nullával kitöltött óra `String.format` hívása az eszköz locale-ját használja, miközben a LED-betűkészlet támogatása nincs igazolva minden számjegyre. **Javaslat:** a kívánt számjegyformátum egyeztetése után explicit Locale vagy locale-független padding; magyar és eltérő számjegykészletű locale ellenőrzése. **Becslés:** 1 óra + 1 óra kompatibilitási próba.

### SA-007 – „Nem használt” preview

**Hely:** `ui/AppIcon.kt:128`, Detekt `UnusedPrivateMember`, `PreviewAppIcon`. **Minősítés:** téves pozitív az Android Studio preview használati módja miatt. A `@Preview` funkciót a tooling használja, normál Kotlin-hívóhely nem szükséges. **Javaslat:** célzott szabálykivétel a preview-ra, indoklással; ne töröljük a fejlesztői előnézetet pusztán emiatt. **Becslés:** 0,25 óra. Súlyos találatként nem számítható be.

### SA-008 – Preview Modifier alapértéke

**Hely:** `ui/GameScreen.kt:319`, Lint `ModifierParameter`. **Minősítés:** a Compose API-konvenciót ténylegesen sérti, de preview-ról van szó; alacsony hatás. **Javaslat:** `modifier: Modifier = Modifier`, a preview konkrét méretezése a törzsben vagy wrapperben. **Becslés:** 0,25 óra + preview. Nem igazolt játékhiba.

### SA-009 – Duplikált activity-címke

**Hely:** `app/src/main/AndroidManifest.xml:14`, Lint `RedundantLabel`. **Minősítés:** valódi redundancia, alacsony. Az application címkéjével megegyezik, így elhagyható; jelenleg az app nevét nem teszi hibássá. **Javaslat:** activity-label törlése és alkalmazásnév ellenőrzése. **Becslés:** 0,25 óra. Súlyos problémaként nem védhető.

### SA-010 – Bitmap launcher ikon density nélkül

**Hely:** `app/src/main/res/drawable/ic_launcher.png`, Lint `IconLocation`; kapcsolódó `IconLauncherShape`. **Minősítés:** valódi erőforrás-konfigurációs kockázat, alacsony/közepes; vizuális következmény eszközön nem ellenőrzött. A skálázás és az eltérő launcherek maszkolása ronthatja az ikont. **Javaslat:** megfelelő density/mipmap és adaptive icon variánsok, kerek és normál launcher ellenőrzése. **Becslés:** 2 óra. A kapcsolódó alakjelzés nem számolható automatikusan külön súlyos hibának.

## Kódáttekintésből származó hibajelöltek (M2-állapot)

**M3-eredmény:** MA-001 → SV-03 (F-039 reprodukálta); MA-002 → SV-02 (F-051, F-052); MA-003 → SV-04 (F-047); MA-004 → SV-05 (F-057, F-048, F-055); MA-005 látens, nem reprodukált. Az alábbi szöveg a reprodukció előtti állapotot őrzi.

Ezek **nem Lint/Detekt által igazolt jelzések**, és nem végrehajtott Androidos hibareprodukciók. Külön GitLab-jegyet érdemelnek a következő ellenőrzéshez. Javításukat nem végeztük el.

### MA-001 – A timer a kezdeti szintet használja

**Hely:** `MainActivity.kt:38–42`. A `LaunchedEffect(Unit)` a belépéskor kiolvasott `viewState` objektumot zárja körül. A későbbi recomposition ugyanazon kulcsnál nem indítja újra a coroutine-t. **Következmény:** a kód alapján a szintkijelző nőhet, az automatikus esés mégis a kezdeti 650 ms-on marad. **Előzetes súlyosság:** magas. **Ellenőrzés:** F-039, szint 1 és 2/10 legalább 10 tick-intervalluma ugyanazon eszközön. **Javaslat:** friss állapot olvasása vagy `rememberUpdatedState`, illetve jól választott effect-kulcs; becslés 1,5 óra + mérés. A játékóra globális ütemezése miatt az első tick külön kezelendő.

### MA-002 – Üres alakzat ejtése nem terminál

**Hely:** `logic/GameViewModel.kt:86–96`; `Spirit.kt:56`. A Reset Running állapotot ad `Spirit.Empty` értékkel az első tickig. Az üres alakzat `location.none` vizsgálata minden eltolásnál igaz, ezért a Drop `while` ciklusának nincs kilépési feltétele ebben az állapotban. **Következmény:** korai ejtés végtelen CPU-ciklust indíthat egy Default workerben, nincs suspension/cancellation pont. **Előzetes súlyosság:** magas. **Ellenőrzés:** az első tick előtt végzett gyors ejtés, elkülönített emulátoron és naplóval; szükség esetén az appfolyamat leállítása. A JUnitban csak az üres geometria igaz, veszélyes végtelen futást nem indítottunk. **Javaslat:** Empty guard és legfeljebb pályamagasságnyi iteráció; becslés 1 óra + regresszió.

### MA-003 – Felszabadított SoundPool újrahasználata

**Hely:** `logic/Utils.kt:71–91`, `MainActivity.kt:onCreate/onDestroy`. A singleton `val sp by lazy` csak egyszer készül el, `release()` után az `init()` ugyanazt a felszabadított poolt használja. **Következmény:** ugyanabban a folyamatban újranyitott vagy újralétrehozott activity hangja hibás lehet. **Előzetes súlyosság:** közepes/magas. **Ellenőrzés:** F-047, azonos folyamatban activity bezárás/újranyitás, hallható effekt + Logcat. **Javaslat:** újrakészíthető pool és applicationContext, aktív stream/loaded státusz kezelése; becslés 2 óra + Androidos regresszió. Összeomlást nem állítunk igazoltként.

### MA-004 – Párhuzamos műveletek régi állapotból dolgozhatnak

**Hely:** `logic/GameViewModel.kt:22–29`, animációk `launch`/`emit` útjai. A `dispatch` az induláskor átadja az állapotpillanatképet, külön coroutine-ok később felülírhatják egymás eredményét. **Következmény:** gyors bemenet, tick vagy némítás animáció közben állapotvesztést okozhat; reprodukció még hiányzik. **Előzetes súlyosság:** közepes/magas. **Ellenőrzés:** F-016 és F-026; serializált műveletsorhoz hasonlítás. **Javaslat:** egyetlen műveletfeldolgozó/actor és rendezett állapotfrissítés; becslés 4 óra + konkurens tesztek. Nem szabad az összes lehetséges versenyhelyzetet külön súlyos találatként számolni.

### MA-005 – A gombismétlő ticker nem remember-elt erőforrás

**Hely:** `ui/GameButton.kt:47,85–110`. A lokális `lateinit ticker` újrakompozíciónál új változó, az eseménycallback az új értéket használhatja, miközben a korábbi csatorna gyűjtése él. Külön dispose-lezárás nincs. **Következmény:** UP/CANCEL úton inicializálatlan hozzáférés vagy elmaradó csatornaleállítás lehetséges. **Előzetes súlyosság:** közepes/magas, **feltételezett**. **Ellenőrzés:** hosszú gombnyomás közbeni recomposition, elengedés és képernyőelhagyás; Logcat/CPU. **Javaslat:** remember-elt nullable Job/channel és onDispose cancel; becslés 2 óra + eszközös ellenőrzés.

## Tizenegy súlyos szabálysértés részletes elemzése (M3)

**Módszer:** MI-ügynökökkel végzett kódáttekintés (két független szempontú átnézés és egy cáfoló ellenőrzés), majd ahol lehetett, **dinamikus megerősítés emulátoron**. Egy tétel Detekt-jelzés; a többit a két eszköz nem jelezte (az SV-01 a Lint hamis negatívja ebben a beállításban). A súlyosság a felhasználói hatás alapján a mi besorolásunk, nem eszközprioritás.

| ID | Szabálysértés | Súlyosság | Észlelés | Megerősítés |
|---|---|---|---|---|
| SV-01 | API 24+ mappában lévő erőforrás minSdk 21 mellett | Kritikus | MI-áttekintés | API 21 összeomlás |
| SV-02 | Garantáltan nem terminálódó ciklus | Kritikus | MI-áttekintés (MA-002) | F-051, F-052 |
| SV-03 | Elavult állapot hosszú életű Compose-effektben | Magas | MI-áttekintés (MA-001) | F-039 |
| SV-04 | Felszabadított erőforrás újrahasználata | Magas | MI-áttekintés (MA-003) | F-047, F-054 |
| SV-05 | Nem sorosított, megosztott állapotmódosítás | Magas | MI-áttekintés (MA-004) | F-057; F-048, F-055 |
| SV-06 | Életciklus: háttérbe lépéskor nem áll le a játék | Magas | MI-áttekintés | F-056 |
| SV-07 | Életciklus: a felhasználói szünet felülírása | Magas | MI-áttekintés | F-053 |
| SV-08 | Nem adaptív, rögzített méretű elrendezés | Magas | MI-áttekintés | F-054 |
| SV-09 | Hiányzó akadálymentességi szemantika (WCAG 4.1.2) | Magas | MI-áttekintés | akadálymentességi fa |
| SV-10 | Elégtelen szövegkontraszt sötét témában (WCAG 1.4.3) | Magas | MI-áttekintés | képernyőkép |
| SV-11 | Túlzott ciklomatikus komplexitás az állapotkezelőben | Magas | Detekt | statikus |

### SV-01 – Csak API 24-től elérhető mappában lévő ikonok

- **Hely:** `res/drawable-v24/ic_baseline_music_off_24.xml`, `…pause_24.xml`; `GameScreen.kt:168,174`
- **Megsértett szabály:** Android erőforrás-minősítők: a feltétel nélkül hivatkozott erőforrásnak minden támogatott API-szinten léteznie kell.
- **Valódiság:** Valódi, reprodukált.
- **Ok:** Nincs alapértelmezett (`res/drawable`) példány.
- **Következmény:** API 21–23 eszközön az app az első képkockánál összeomlik (API 21-en igazolt, 22–23 következtetés).
- **Javítási javaslat:** A két XML áthelyezése `res/drawable` alá; API 21 füstteszt.
- **Becsült ráfordítás:** 1 óra
- **Bizonyíték:** [Logcat](../reports/functional/api21/F-001.logcat.txt), BUG-01 [hibajegy](Compose_Tetris_Hibajegyek.md)

### SV-02 – Végtelen ciklus üres alakzat ejtésekor

- **Hely:** `logic/GameViewModel.kt` Drop ág; `Spirit.kt` `isValidInMatrix`
- **Megsértett szabály:** Minden ciklusnak garantáltan terminálnia kell; háttérkorutin legyen megszakítható.
- **Valódiság:** Valódi, reprodukált.
- **Ok:** Üres alakzatnál a `location.none` mindig igaz.
- **Következmény:** Egy mag 100%-on; 4 magos eszközön a 4. alkalom után a játék befagy.
- **Javítási javaslat:** Empty-ellenőrzés és a pályamagassággal korlátozott ciklus.
- **Becsült ráfordítás:** 1 óra
- **Bizonyíték:** [F-051](../reports/functional/api35/F-051.txt), [F-052](../reports/functional/api35/F-052.txt)

### SV-03 – A játékóra a kezdeti szintet használja

- **Hely:** `MainActivity.kt:36–43`
- **Megsértett szabály:** Compose effect-szabály: a hosszú életű effekt változó bemenete legyen kulcs vagy frissen olvasott állapot. README játékszabály: a sebesség nő.
- **Valódiság:** Valódi, reprodukált.
- **Ok:** A `LaunchedEffect(Unit)` az első `viewState` példányt zárja körül.
- **Következmény:** A nehézség nem nő; a dokumentált játékszabály nem teljesül.
- **Javítási javaslat:** A cikluson belül `viewModel.viewState.value.level`.
- **Becsült ráfordítás:** 0,5 óra + mérés
- **Bizonyíték:** [F-039](../reports/functional/api35/F-039.txt): 650/667/652 ms

### SV-04 – Felszabadított SoundPool újrahasználata

- **Hely:** `logic/Utils.kt:70–91`, `MainActivity.kt` `onDestroy`
- **Megsértett szabály:** SoundPool API: `release()` után a példány nem használható.
- **Valódiság:** Valódi, reprodukált.
- **Ok:** `by lazy` singleton, amely nem jön létre újra.
- **Következmény:** Back vagy elforgatás után a folyamat végéig nincs hang.
- **Javítási javaslat:** Nullázható példány, `init()`-ben új létrehozás.
- **Becsült ráfordítás:** 1,5 óra
- **Bizonyíték:** [F-047](../reports/functional/api35/F-047.txt), [F-054](../reports/functional/api35/F-054.txt)

### SV-05 – Nem sorosított állapotmódosítás

- **Hely:** `logic/GameViewModel.kt:22–30, 204–206`
- **Megsértett szabály:** Egyirányú adatfolyam: az olvasás–módosítás–írás legyen atomi vagy sorosított.
- **Valódiság:** Valódi; az elveszett frissítés közvetlen próbával igazolt, az elakadásokkal való kapcsolat valószínű.
- **Ok:** Akciónként külön korutin `Dispatchers.Default`-on, a hívás pillanatának állapotából; feltétel nélküli felülírás.
- **Következmény:** Elveszett akciók; időszakosan beragadó törlőanimáció.
- **Javítási javaslat:** Egyetlen akciósor (Channel), mindig az aktuális állapotból.
- **Becsült ráfordítás:** 4 óra + konkurens tesztek
- **Bizonyíték:** [F-057](../reports/functional/api35/F-057.txt) 199/200; [F-048 hibás futás](../reports/functional/api35/reruns/F-048_run4.txt), [F-055](../reports/functional/api35/F-055.txt)

### SV-06 – Sortörlés alatt elvesző szünetkérés

- **Hely:** `GameViewModel.kt:52–54, 154–159`, `MainActivity.kt:38–54`
- **Megsértett szabály:** Android életciklus: háttérben a játékciklus álljon le.
- **Valódiság:** Valódi, reprodukált (szűk, kb. 0,5 s-os időablak).
- **Ok:** A `Pause` csak `Running` állapotban hat; a tick nem életciklushoz kötött.
- **Következmény:** A játék a háttérben folytatódik, a játékos elveszítheti.
- **Javítási javaslat:** Függő szünet megjegyzése; tick `repeatOnLifecycle(RESUMED)` alatt.
- **Becsült ráfordítás:** 2 óra
- **Bizonyíték:** [F-056](../reports/functional/api35/F-056.txt)

### SV-07 – A visszatérés felülírja a játékos szünetét

- **Hely:** `MainActivity.kt` lifecycle-observer
- **Megsértett szabály:** Felhasználói állapot megőrzése életciklus-váltáskor.
- **Valódiság:** Valódi viselkedés, reprodukált; az elvárás MI által javasolt, a csapat elfogadására vár.
- **Ok:** `onResume` feltétel nélkül `Resume`-ot küld.
- **Következmény:** A szüneteltetett játék azonnal fut, váratlan veszteség.
- **Javítási javaslat:** Csak a rendszer által okozott szünet feloldása.
- **Becsült ráfordítás:** 1 óra
- **Bizonyíték:** [F-053](../reports/functional/api35/F-053.txt)

### SV-08 – Rögzített méretű, nem adaptív elrendezés

- **Hely:** `ui/GameBody.kt`, `AndroidManifest.xml`
- **Megsértett szabály:** Android adaptív elrendezés: minden engedélyezett tájolásban használható felület.
- **Valódiság:** Valódi, reprodukált.
- **Ok:** Kb. 665 dp fix magasság görgetés és fekvő változat nélkül.
- **Következmény:** Fekvő nézetben nem lehet irányítani a játékot.
- **Javítási javaslat:** Rendelkezésre álló helyhez méretezés; rövid távon álló tájolás.
- **Becsült ráfordítás:** 10 óra (rövid táv: 0,5)
- **Bizonyíték:** [kép](../reports/functional/api35/F-054_1_landscape.png)

### SV-09 – Vezérlők akadálymentességi szemantika nélkül

- **Hely:** `ui/GameButton.kt:67–116`, `ui/GameBody.kt:133–219`
- **Megsértett szabály:** WCAG 2.1 SC 4.1.2 (név, szerep, érték); Android akadálymentességi irányelv.
- **Valódiság:** Valódi (az akadálymentességi fán igazolt); TalkBackkel nem próbáltuk.
- **Ok:** `pointerInteropFilter` nem ad kattintás-szemantikát; üres gombtartalom leírás nélkül.
- **Következmény:** Képernyőolvasóval a mozgatás nem aktiválható, a beállítógombok névtelenek.
- **Javítási javaslat:** `semantics { role; contentDescription; onClick }`.
- **Becsült ráfordítás:** 4 óra
- **Bizonyíték:** [uiautomator dump](../reports/functional/accessibility-uiautomator-api35.xml)

### SV-10 – Elégtelen kontraszt sötét témában

- **Hely:** `ui/GameScreen.kt:135–150`, `ui/GameBody.kt:71–78`
- **Megsértett szabály:** WCAG 2.1 SC 1.4.3: legalább 4,5:1 (nagy szövegnél 3:1).
- **Valódiság:** Valódi, képernyőképen látható; a kontraszt a színekből számolt.
- **Ok:** A `Text` a téma tartalomszínét örökli, a háttér rögzített világos.
- **Következmény:** Kb. 2,4:1 (kijelző) és 1,6:1 (cím).
- **Javítási javaslat:** Explicit sötét szövegszín.
- **Becsült ráfordítás:** 1 óra
- **Bizonyíték:** [kép](../reports/functional/appearance-dark/F-058_1_appearance.png)

### SV-11 – Túlkomplex állapotkezelő metódus

- **Hely:** `logic/GameViewModel.kt:26` `reduce`
- **Megsértett szabály:** Detekt `CyclomaticComplexMethod` (35, küszöb 15) és `LongMethod` (129, küszöb 60).
- **Valódiság:** Valódi karbantarthatósági szabálysértés (lásd SA-001).
- **Ok:** Mozgás, animáció, pontozás, hang és életciklus egy metódusban.
- **Következmény:** Itt található az SV-02 és SV-05 hiba is; a módosítás kockázata magas.
- **Javítási javaslat:** Műveletenként tiszta állapotátmenetek, külön mellékhatások.
- **Becsült ráfordítás:** 6 óra + regresszió
- **Bizonyíték:** [Detekt XML](../reports/static/detekt.xml)

### További, alacsonyabb súlyosságú megállapítások (nem számítanak a tizenegy súlyos közé)

| Megállapítás | Hely | Súlyosság |
|---|---|---|
| Canvas-méretek nyers pixelben; a Next előnézet kilóg (BUG-11) | `GameScreen.kt:118–221` | Közepes |
| Animációs korutinok nem megszakíthatók, ismételt Reset párhuzamos animációt indít | `GameViewModel.kt` | Közepes |
| Ticker és `InteractionSource` nincs `remember`-elve (látens, nem reprodukált; MA-005) | `GameButton.kt:46–112` | Közepes |
| `setMaxStreams` kétszer hívva, a második egy stream-típus konstanssal (valószínűleg `AudioAttributes` volt a szándék) | `Utils.kt:72` | Közepes |
| LED-számjegyek rögzített 8 dp cellái nagy betűméretnél | `LedNumber.kt` | Közepes |
| 15 dp-s látható beállítógombok | `GameBody.kt:313` | Alacsony |

## Eszközök korlátai (kalibrációs tanulság)

A Detekt pozitív/negatív kontrollja a fenti szabályokra működött. A Lint a debug variánson nem jelezte az SV-01 erőforrás-hibát, pedig az reprodukálhatóan összeomlást okoz: ez ebben a konfigurációban **hamis negatív**. A tisztán eszközös elemzés tehát a két kritikus hibát nem találta volna meg. Külön Lint-kontrollminta nem készült.

Lefedettség: a csapat 2026.11.01-i mérése a [köztes riport 4.5. fejezetében](Compose_Tetris_Koztes_Riport.md) szerepel (játéklogika sorlefedettség 77,4%, teljes projekt 21,9%); a termékkód azóta nem változott.
