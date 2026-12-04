"""Runs the instrumented functional cases one process at a time and collects evidence.

Usage: python tools/run_functional.py --adb PATH --serial emulator-5554 --out reports/functional/api35 [ids...]
Both APKs must already be installed.
"""
import argparse
import datetime
import hashlib
import json
import pathlib
import subprocess

PKG = "com.jetgame.tetris"
RUNNER = f"{PKG}.test/androidx.test.runner.AndroidJUnitRunner"


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--adb", required=True)
    parser.add_argument("--serial", required=True)
    parser.add_argument("--out", required=True)
    parser.add_argument("ids", nargs="*", help="e.g. 1 2 39; default: 1..57")
    args = parser.parse_args()
    out = pathlib.Path(args.out)
    out.mkdir(parents=True, exist_ok=True)

    def adb(*cmd, timeout=60):
        return subprocess.run([args.adb, "-s", args.serial, *cmd], capture_output=True, timeout=timeout).stdout

    def text(*cmd, **kw):
        return adb(*cmd, **kw).decode("utf-8", "replace").replace("\r", "")

    prop = lambda name: text("shell", "getprop", name).strip()
    apk_path = text("shell", "pm", "path", PKG).strip().splitlines()[0].split(":", 1)[1]
    environment = {
        "device": prop("ro.product.model"),
        "android": prop("ro.build.version.release"),
        "api": prop("ro.build.version.sdk"),
        "screen": text("shell", "wm", "size").strip(),
        "density": text("shell", "wm", "density").strip(),
        "installed_apk_sha256": hashlib.sha256(adb("exec-out", "cat", apk_path, timeout=120)).hexdigest(),
        "executor": "automated instrumented run (AndroidJUnitRunner), prepared with AI assistance",
    }

    summary_file = out / "results.json"
    summary = json.loads(summary_file.read_text("utf-8")) if summary_file.exists() else {"cases": {}}
    summary["environment"] = environment

    for number in [int(i) for i in args.ids] or range(1, 58):
        case = f"F-{number:03d}"
        adb("shell", "am", "force-stop", PKG)
        adb("shell", f"run-as {PKG} rm -rf files/evidence")
        adb("shell", "input", "keyevent", "KEYCODE_HOME")
        adb("logcat", "-c")
        started = datetime.datetime.now().astimezone().isoformat(timespec="seconds")
        try:
            log = text("shell", "am", "instrument", "-w", "-r", "-e", "class",
                       f"{PKG}.FunctionalTest#f{number:03d}", RUNNER, timeout=150)
        except subprocess.TimeoutExpired:
            log = "TIMEOUT after 150 s"
        (out / f"{case}.instrument.txt").write_text(log, "utf-8")
        logcat = text("logcat", "-d", "-v", "time", "AndroidRuntime:E", "TestRunner:I", "ActivityManager:E",
                      "SoundPool:W", "System.err:W", "*:F")
        (out / f"{case}.logcat.txt").write_text(logcat, "utf-8")

        names = text("shell", f"run-as {PKG} ls files/evidence").split()
        report, shots = "", []
        for old in out.glob(f"{case}_*.png"):
            old.unlink()
        for name in names:
            if not name.startswith(case):
                continue
            data = adb("exec-out", "run-as", PKG, "cat", f"files/evidence/{name}")
            (out / name).write_bytes(data)
            if name.endswith(".png"):
                shots.append(name)
            else:
                report = data.decode("utf-8", "replace")

        if "OK (1 test)" in log and report.startswith("RESULT: CHECKS_OK"):
            verdict = "PASS"
        elif report.startswith("RESULT:") and "FAILURES!!!" in log:
            verdict = "FAIL"
        else:
            verdict = "ERROR"  # no usable observation: needs analysis, never counted as executed
        summary["cases"][case] = {"verdict": verdict, "started": started,
                                  "observations": report.splitlines()[1:], "screenshots": sorted(shots)}
        summary_file.write_text(json.dumps(summary, indent=2, ensure_ascii=False), "utf-8")
        print(case, verdict, flush=True)
        if verdict != "PASS":
            for line in report.splitlines():
                if line.startswith("FAILED"):
                    print("    ", line[:300])
            if verdict == "ERROR":
                print(log[-1500:])


if __name__ == "__main__":
    main()
