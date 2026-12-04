# Compose Tetris – Egység- és integrációs tesztriport

**Azonosító:** ALPHA-TETRIS-UT-002 · **Verzió:** 1.2 · **Dátum:** 2026.12.04.
**Kapcsolódó feladat:** [#7 – Kiegészítő JUnit-csomag](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/7).
**Tesztelt upstream:** [`234416c455cd0b5524b7f2a7e91aaa9f6206457a`](https://github.com/vitaviva/compose-tetris/tree/234416c455cd0b5524b7f2a7e91aaa9f6206457a).

## Vezető eredmény

**2026.11.01-jén mind a 87 tesztfutás sikeres: 0 failure, 0 error, 0 skipped.** A Gradle-feladatokat újrafuttatásra kényszerítve hajtottuk végre; a buildnapló 40 végrehajtott feladatot és 49 másodperces sikeres buildet rögzít. A JUnit-futások kezdő időpontjai UTC szerint 2026-11-01T16:57:49 és 2026-11-01T16:57:50; a suite-idők összege 0.681 másodperc. Ezek gépidők, nem személyórák.

Minden futás neve, paramétere, eredménye és időtartama a **[87 kitöltött teszteredményt tartalmazó mellékletben](../reports/unit/test-cases.md)** szerepel. A nyers bizonyíték a [JUnit XML](../reports/unit/xml/), a [HTML jelentés](../reports/unit/html/index.html), a [buildnapló](../reports/environment/gradle-verification-20261101.log) és a [gépileg összesített eredmény](../reports/run-summary.json).

## Eredmények osztályonként

| Osztály | Futás | PASS | FAIL / ERROR / SKIP | Ellenőrzési terület |
|---|---:|---:|---|---|
| ExampleUnitTest | 1 | 1 | 0 / 0 / 0 | Eredeti infrastruktúrapróba (2+2) |
| BrickTest | 5 | 5 | 0 / 0 / 0 | Téglalap, üres tartomány, eltolás, alakzatkonverzió |
| GameActionIntegrationTest | 13 | 13 | 0 / 0 / 0 | Reset, pause/resume, némításállapot, mozgás, forgatás, drop, tick, rögzítés, sortörlés |
| LineClearingIntegrationTest | 9 | 9 | 0 / 0 / 0 | 0–4 teljes sor és egymástól távoli sorok törlése; maradó cellák eltolása |
| ScoreTest | 5 | 5 | 0 / 0 / 0 | 0–4 sorhoz 0/100/300/700/1500 pont |
| ShapeContractTest | 28 | 28 | 0 / 0 / 0 | Hét alakzat, négy külön cella, négy forgatás, orientációk és Brick-konverzió |
| SpiritTest | 11 | 11 | 0 / 0 / 0 | Geometria, pályaszél, ütközés, üres alakzat és tartalék |
| ViewStateLevelTest | 11 | 11 | 0 / 0 / 0 | 0/19/20/21/39/40/179/180/199/200/999 soros szinthatárok |
| ViewStateTest | 4 | 4 | 0 / 0 / 0 | Kezdeti állapot, tartalék, következő elem és állapotjelzők |
| **Összesen** | **87** | **87** | **0 / 0 / 0** | **64 egység + 22 integráció + 1 infrastruktúra** |

## Tesztadatok, módszer és értékelés

A logikai tesztek előkészített koordinátalistákat és parametrizált alakzat-/szintadatokat használnak. A hét alakzat négy-négy szerződésellenőrzése 28 külön futás. A ViewModel-integráció a valódi `dispatch` és `updateBricks` útjait ellenőrzi; a privát állapot előkészítéséhez reflectiont alkalmaz. A coroutine Main dispatcherét tesztdispatcher helyettesíti, a valódi Default dispatcher állapotára legfeljebb 5 másodpercet vár a segéd. A teszt lezárja a ViewModel scope-ját és visszaállítja a Main dispatchert.

Az új futás nem jelzett termékhibát a tesztelt állításokban. A korábbi fejlesztéskor javított -0.0/+0.0 assertion tesztkódhiba volt; nem alkalmazáshibaként számoljuk el. A fő alkalmazáskód 42 manifestált fájlja egyezik a rögzített GitHub-verzióval. A saját tesztforrásokat és a tesztkonfigurációt a [hash-manifest](../reports/unit/test-source-manifest.json) azonosítja.

## Korlátok és reprodukálás

A forrás a GitHub-projektben és a helyi munkapéldányban marad; a GitLabon a dokumentáció és a futási eredmények szerepelnek. A saját JUnit-csomag helyi kiegészítés, nem az upstream eredeti tesztcsomagja. Függőségei JUnit 4.13.2 és kotlinx-coroutines-test 1.6.0; `unitTests.returnDefaultValues = true`. A [környezeti riport](Compose_Tetris_Kornyezet.md) tartalmazza a pontos eszközverziókat.

```powershell
# A saját tesztekkel kiegészített Compose Tetris munkapéldányból:
.\gradlew.bat :app:testDebugUnitTest :app:lintDebug :app:assembleDebug --no-daemon --console=plain --rerun-tasks --max-workers=2
```

A némított sound fixture és az Android stubok miatt a hang, UI, Activity-lifecycle és emulátorsebesség nem igazolt. A 12 pontos lerakási bónusz és a 10-es szintkorlát forrásból származtatott logikai tesztbázis. A 2026.11.01-i lefedettségmérés a [köztes riport 4.5. fejezetében](Compose_Tetris_Koztes_Riport.md) szerepel; a 100%-os sikerarány nem 100%-os lefedettség. A futások nem helyettesítik az F-001…F-050 Androidos eseteinek végrehajtását. A következő szakaszban a csapattársi kódreview és a változtatások utáni regressziós futtatás folytatja az ellenőrzést.

## 2026.12.04-i regressziós ismétlés

`:app:testDebugUnitTest` és `:app:lintDebug --rerun-tasks`: sikeres, **87/87 PASS**, 0 failure/error/skipped. [XML-ek](../reports/regression-20261204/), [napló](../reports/environment/gradle-verification-20261204.log).

A tesztforrások másolata: [reports/unit/source](../reports/unit/source/). 1.2 (2026.12.04.): regressziós ismétlés, lefedettségi hivatkozás.
