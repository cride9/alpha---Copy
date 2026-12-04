# Compose Tetris – Környezet és verzióazonosítás

**Azonosító:** ALPHA-TETRIS-ENV-002 · **Verzió:** 1.4 · **Dátum:** 2026.12.04.
**Kapcsolódó feladat:** [#3 – Környezet és APK](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/3).

## Forrás és eredmények helye

Az alkalmazás forrása a [GitHub-projekt](https://github.com/vitaviva/compose-tetris), vizsgált commitja [`234416c455cd0b5524b7f2a7e91aaa9f6206457a`](https://github.com/vitaviva/compose-tetris/tree/234416c455cd0b5524b7f2a7e91aaa9f6206457a). A [MIT-licenc](https://github.com/vitaviva/compose-tetris/blob/234416c455cd0b5524b7f2a7e91aaa9f6206457a/LICENSE) az upstreamben található. A GitLab ALPHA repó dokumentációt, nyers eredményeket és mérési manifesteket tartalmaz; nem szükséges ide másolni a teljes alkalmazást vagy az SDK-t.

A helyi GitHub-checkout és a saját JUnit-tesztekkel kiegészített munkapéldány 42 main fájlját 2026.11.01-jén a [forrásmanifest](../reports/environment/source-manifest.json) SHA-256 értékeivel összehasonlítottuk: **42/42 egyezés**. Az alkalmazás fő forrásai és erőforrásai változatlanok; a kiegészítések tesztforrások és tesztfüggőségek. A [tesztforrás-manifest](../reports/unit/test-source-manifest.json) ezeket külön azonosítja.

## A november 1-i futás környezete

| Eszköz / beállítás | Érték |
|---|---|
| Operációs rendszer | Windows, helyi munkakörnyezet |
| JDK | Eclipse Temurin 17.0.20.1+1 |
| Gradle | 7.3-rc-1 |
| Android Gradle Plugin / Lint | 7.1.2 |
| Kotlin / Compose | 1.6.10 / 1.1.1 |
| compileSdk / targetSdk / minSdk | 32 / 32 / 21 |
| Android SDK platform / build-tools | API 32 / 30.0.3 |
| ADB platform-tools | 37.0.1 |
| Detekt CLI | 1.23.8; alapkonfiguráció, típusfeloldás nélkül |
| Tesztfüggőségek | JUnit 4.13.2, kotlinx-coroutines-test 1.6.0 |

Beszerzési URL-ek és archívumhash-ek: [tool-manifest.json](../reports/environment/tool-manifest.json). Az eszközöket a meglévő helyi telepítésből használtuk; rendszerbeállítást nem módosítottunk.

## Végrehajtott feladatok és APK

A `:app:testDebugUnitTest`, `:app:lintDebug` és `:app:assembleDebug` feladatok 2026.11.01-jén sikeresen lefutottak, `--rerun-tasks` kapcsolóval. A [napló](../reports/environment/gradle-verification-20261101.log) **40 végrehajtott feladatot, 49 másodpercet és BUILD SUCCESSFUL** eredményt rögzít. A teszteredmény 87/87 sikeres; Lint 23 warning/0 error; Detekt 101 jelzés. Az összesítést a [run-summary.json](../reports/run-summary.json) tartalmazza. A korábbi alapmérés összesítője a [2026.10.09-i JSON](../reports/run-summary-20261009.json).

Az új debug APK SHA-256 értéke: **`9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5`**. A buildkimenet a helyi alkalmazásprojektben marad, nem került a GitLabra. Egy új build hash-e változhat; a valóban telepített APK hash-ét külön kell a funkcionális jegyzőkönyvben rögzíteni.

## Androidos végrehajtási környezet

**M2-állapot (2026.11.01.); az M3 végrehajtást lásd a dokumentum végén.** A telefonos vizsgálatok az M3 időszakban lesznek végrehajtva. A [november 1-i ADB-eszközlista](../reports/environment/devices-20261101.txt) üres, és kitöltendő. Az M3 környezet-előkészítés része telefon vagy Android-emulátor biztosítása; a terv elsődleges API 35 és másodlagos API 21 környezetet tartalmaz. A következő futásoknál rögzítjük az eszközt, az Android-verziót, a felbontást és a ténylegesen telepített APK hash-ét.

```powershell
adb devices -l
adb -s ESZKOZAZONOSITO install -r app\build\outputs\apk\debug\app-debug.apk
adb -s ESZKOZAZONOSITO shell am start -n com.jetgame.tetris/.MainActivity
```

A sikeres build és JVM-teszt nem igazolja a tényleges telepítést. A kézi eredmények a [funkcionális jegyzőkönyvbe](Compose_Tetris_Funkcionalis_Jegyzokonyv.md) kerülnek.

## M3: emulátoros végrehajtás (2026.12.04.)

| Adat | Érték |
|---|---|
| Emulátor | Android Emulator 37.2.13, WHPX, headless, `swiftshader_indirect` |
| Elsődleges AVD | Android 15 / API 35, x86_64, 480×960, 160 dpi, 4 mag, 3072 MB |
| Másodlagos AVD | Android 5.0 / API 21, x86_64, 480×960 |
| Telepített APK SHA-256 | `9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5` (a november 1-jei APK) |
| Futtató | AndroidJUnitRunner, [FunctionalTest.kt](../reports/functional/source/FunctionalTest.kt), [run_functional.py](../reports/functional/source/run_functional.py) |
| Hozzáadott tesztfüggőség | `androidx.test.ext:junit:1.1.5`, `androidx.test:runner:1.5.2` |

A „telefonos” elnevezés a korábbi fejezetekben a tervet őrzi; a végrehajtás emulátoron történt, fizikai telefonon nem.
