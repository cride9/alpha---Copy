# Compose Tetris – Funkcionális tesztvégrehajtási jegyzőkönyv

**Azonosító:** ALPHA-TETRIS-EXEC-003 · **Verzió:** 2.2 · **Dátum:** 2026.12.04.
**Szakasz:** M3, végrehajtás.
**Kapcsolódó feladat:** [#6 – Funkcionális végrehajtás](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/6).
**Tesztbázis:** [50 esetes specifikáció](Compose_Tetris_Funkcionalis_Tesztek.md) · **Hibák:** [hibajegyzék](Compose_Tetris_Hibajegyek.md)

## 1. Összesítés

| Mutató | Érték |
|---|---|
| Specifikált eset | 50 |
| Végrehajtott és értékelt (API 35) | 50 |
| PASS | 47 |
| FAIL | 3 (F-039, F-047, F-048) |
| BLOCKED / NOT RUN (API 35) | 0 / 0 |
| Sikerarány | 94 % |
| Gépi eredmény az esetek utolsó futásában ([results.json](../reports/functional/api35/results.json)) | 48 PASS, 2 FAIL (F-039, F-047). F-048 utolsó futása sikeres, de időszakos elakadása miatt a verdikt FAIL |
| Helyettesítő orákulumú hangesetek | F-041–F-044: lejátszás-indítás az audioszolgáltatásban; emberi meghallgatás nem történt |
| Kiegészítő hibapróbák (F-051–F-057, a 50-en felül) | 7 végrehajtva, 7 FAIL |
| Másodlagos környezet (API 21) | F-001 FAIL (indításkor összeomlik); a többi 10 alappróba-eset BLOCKED |

## 2. Végrehajtás módja és környezete

**A futás automatizált volt, nem kézi tesztelés.** AndroidJUnitRunner instrumentált teszt ([forrás](../reports/functional/source/FunctionalTest.kt), [futtató](../reports/functional/source/run_functional.py)), amelyet MI-segédlet (Claude Code) készített és futtatott 2026.12.04-én. Emberi tesztelő a futást nem végezte; a csapat felülvizsgálata még nincs rögzítve.

- **Bemenet:** valódi érintési események az Android bemeneti rendszerén keresztül a képernyőn látható gombokra; Home/Back rendszerművelet; elforgatás.
- **Előfeltétel (szürkedobozos fixture):** a specifikáció A, R, ROW-k stb. állapotait a teszt a `GameViewModel` állapotának közvetlen beállításával hozta létre (a specifikációban tervezett debuggeres beállítás automatizált megfelelője).
- **Orákulum:** a `GameViewModel` állapota, az akadálymentességi fa szövegei, képernyőképek; hangnál a `dumpsys audio` lejátszás-indítási eseményei.
- **Elszigetelés:** minden eset külön alkalmazásfolyamatban.

| Adat | Elsődleges | Másodlagos |
|---|---|---|
| Eszköz | Android Emulator 37.2.13, x86_64, headless, swiftshader | ugyanaz |
| Android | 15 (API 35) | 5.0 (API 21) |
| Képernyő | 480×960, 160 dpi; 4 mag, 3072 MB | 480×960 |
| Telepített APK SHA-256 | `9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5` (a [gépi összesítő](../reports/functional/api35/results.json) a telepített fájlból számolta) | ugyanez a fájl |
| Időzóna | Europe/Budapest | – |

Az alkalmazás fő forrása és a tesztelt APK nem változott; csak instrumentált tesztkód és tesztfüggőség (`androidx.test.ext:junit:1.1.5`, `androidx.test:runner:1.5.2`) került a helyi munkapéldányba. A teszttervben szereplő „Pixel 2, 1080×1920” profil helyett kisebb felbontású emulátorprofilt használtunk (eltérés).

## 3. Eredmények esetenként

| ID | Eredmény | Prio. | Kezdés | Elvárt eredmény | Tényleges eredmény | Bizonyíték |
|---|---|---|---|---|---|---|
| F-001 | PASS | P1 | 21:17:29 | Kezdőfelület és minden vezérlő megjelenik, nincs crash/ANR | Kezdőfelület és mind a 8 vezérlő megjelent, Onboard állapot; összeomlás nem volt (API 35). | [napló](../reports/functional/api35/F-001.txt) · kép [1](../reports/functional/api35/F-001_1_start.png) |
| F-002 | PASS | P1 | 21:17:39 | Running állapot és egy aktív alakzat jelenik meg; nincs több aktív alakzat | Reset után Running; egy 4 cellás alakzat jelent meg és a következő tickre lejjebb esett. | [napló](../reports/functional/api35/F-002.txt) · kép [1](../reports/functional/api35/F-002_1_running.png) |
| F-003 | PASS | P1 | 21:17:49 | 0 pont, 0 sor, szint 1 | Score=0, Lines=0, Level=1. | [napló](../reports/functional/api35/F-003.txt) · kép [1](../reports/functional/api35/F-003_1_counters.png) |
| F-004 | PASS | P1 | 21:17:57 | Szünetjelzés aktív; alakzat és pont/sor nem változik | Paused; az állapot 2 s alatt nem változott. | [napló](../reports/functional/api35/F-004.txt) · kép [1](../reports/functional/api35/F-004_1_paused.png) [2](../reports/functional/api35/F-004_2_after2s.png) |
| F-005 | PASS | P1 | 21:18:08 | Ugyanaz a játék folytatódik, az alakzat lejjebb jut, értékek nem nullázódnak | Folytatódott a játék, az alakzat lejjebb jutott, Score=24 és Lines=3 megmaradt. | [napló](../reports/functional/api35/F-005.txt) · kép [1](../reports/functional/api35/F-005_1_paused.png) [2](../reports/functional/api35/F-005_2_resumed.png) |
| F-006 | PASS | P1 | 21:18:18 | Minden geometria, pont és sor változatlan; szünet megmarad | Az öt játékbemenet után az állapot teljesen változatlan. | [napló](../reports/functional/api35/F-006.txt) · kép [1](../reports/functional/api35/F-006_1_after.png) |
| F-007 | PASS | P1 | 21:18:29 | Üres Onboard állapot, 0 pont, 0 sor, szint 1; régi blokk nincs (B2) | Törlőanimáció után üres Onboard, 0 pont, 0 sor, szint 1. | [napló](../reports/functional/api35/F-007.txt) · kép [1](../reports/functional/api35/F-007_1_before.png) [2](../reports/functional/api35/F-007_2_after.png) |
| F-008 | PASS | P1 | 21:18:41 | Üres Onboard, 0 pont/sor, szint 1; régi játék nem folytatódik (B2) | Szünetből Reset: üres Onboard, 0 pont, 0 sor, szint 1. | [napló](../reports/functional/api35/F-008.txt) · kép [1](../reports/functional/api35/F-008_1_before.png) [2](../reports/functional/api35/F-008_2_after.png) |
| F-009 | PASS | P1 | 21:18:52 | Mind a négy cella x-e pontosan -1; forma változatlan | Mind a négy cella x-e 1-gyel csökkent (x=4), a forma változatlan. | [napló](../reports/functional/api35/F-009.txt) · kép [1](../reports/functional/api35/F-009_1_before.png) [2](../reports/functional/api35/F-009_2_after.png) |
| F-010 | PASS | P1 | 21:19:01 | Mind a négy x pontosan +1; forma változatlan | Mind a négy cella x-e 1-gyel nőtt (x=6). | [napló](../reports/functional/api35/F-010.txt) · kép [1](../reports/functional/api35/F-010_1_before.png) [2](../reports/functional/api35/F-010_2_after.png) |
| F-011 | PASS | P1 | 21:19:10 | Az alakzat egy sorral lejjebb kerül; ha a tick egybeesik, ismételd meg a mérést | Az alakzat egy sorral lejjebb került. | [napló](../reports/functional/api35/F-011.txt) · kép [1](../reports/functional/api35/F-011_1_before.png) [2](../reports/functional/api35/F-011_2_after.png) |
| F-012 | PASS | P1 | 21:19:18 | Egyik cella x-e sem negatív, a bal határon nem mozdul tovább | Három balra után is x=0. | [napló](../reports/functional/api35/F-012.txt) · kép [1](../reports/functional/api35/F-012_1_wall.png) |
| F-013 | PASS | P1 | 21:19:27 | Egyik cella x-e sem >11, a jobb határon nem mozdul tovább | Három jobbra után is x=11. | [napló](../reports/functional/api35/F-013.txt) · kép [1](../reports/functional/api35/F-013_1_wall.png) |
| F-014 | PASS | P1 | 21:19:36 | Az oldalirányú mozgás elutasított, nincs átfedés, rögzített blokkok megmaradnak | Az oldalirányú mozgás elutasítva (x=5), átfedés nincs, a rögzített cellák megmaradtak. | [napló](../reports/functional/api35/F-014.txt) · kép [1](../reports/functional/api35/F-014_1_before.png) [2](../reports/functional/api35/F-014_2_after.png) |
| F-015 | PASS | P1 | 21:19:44 | Nincs y>23 cella; a következő tick az alakzatot rögzíti és újat ad | Legalsó cella y=23; a következő tick rögzítette (12 pont) és új alakzat jött. | [napló](../reports/functional/api35/F-015.txt) · kép [1](../reports/functional/api35/F-015_1_floor.png) [2](../reports/functional/api35/F-015_2_locked.png) |
| F-016 | PASS | P1 | 22:12:28 | Pontosan egy sor számolódik el, nincs átfedés/crash; 112 pont, 1 sor (B2) | Pontosan 1 sor, 112 pont, a játék futott tovább. Mind az 5 ejtés és összesen 10–12 érintés a törlőanimáció alatt ment ki a 15-ből; 6/6 futás sikeres (lásd 4. fejezet). | [napló](../reports/functional/api35/F-016.txt) · kép [1](../reports/functional/api35/F-016_1_after.png) · [ismétlések](../reports/functional/api35/reruns/) |
| F-017 | PASS | P1 | 21:20:01 | Az I függőlegesből vízszintesre fordul, 4 cellával, ütközés nélkül | Az I vízszintesre fordult, 4 cella a pályán belül. | [napló](../reports/functional/api35/F-017.txt) · kép [1](../reports/functional/api35/F-017_1_before.png) [2](../reports/functional/api35/F-017_2_after.png) |
| F-018 | PASS | P1 | 22:06:34 | Eredeti orientáció és x-origó visszaáll; forgatás nem okoz külön y-eltolást a szabad térben | Négy forgatás után eredeti orientáció és x-origó; egyik forgatás sem tolta el y irányban. | [napló](../reports/functional/api35/F-018.txt) · kép [1](../reports/functional/api35/F-018_1_T-rot1.png) [2](../reports/functional/api35/F-018_2_T-rot2.png) [3](../reports/functional/api35/F-018_3_T-rot3.png) [4](../reports/functional/api35/F-018_4_T-rot4.png) |
| F-019 | PASS | P1 | 21:20:19 | Korrekcióval vagy elutasítással minden x 0…11, nincs átfedés | Fal melletti forgatás korrigálva: cellák x=0…3. | [napló](../reports/functional/api35/F-019.txt) · kép [1](../reports/functional/api35/F-019_1_before.png) [2](../reports/functional/api35/F-019_2_after.png) |
| F-020 | PASS | P1 | 21:20:28 | Korrekció vagy elutasítás, pályán belüli és ütközésmentes eredmény | Fal melletti forgatás korrigálva: cellák x=8…11. | [napló](../reports/functional/api35/F-020.txt) · kép [1](../reports/functional/api35/F-020_1_before.png) [2](../reports/functional/api35/F-020_2_after.png) |
| F-021 | PASS | P1 | 21:20:36 | Nem keletkezik y>23 cella; nincs rögzített cellával átfedés | Pályaalji forgatás felfelé korrigálva: cellák y=20…23. | [napló](../reports/functional/api35/F-021.txt) · kép [1](../reports/functional/api35/F-021_1_before.png) [2](../reports/functional/api35/F-021_2_after.png) |
| F-022 | PASS | P1 | 21:20:46 | Az ütköző forgatás elutasított, rögzített cellák nem törlődnek | Az ütköző forgatás elutasítva, a rögzített cella megmaradt. | [napló](../reports/functional/api35/F-022.txt) · kép [1](../reports/functional/api35/F-022_1_before.png) [2](../reports/functional/api35/F-022_2_after.png) |
| F-023 | PASS | P1 | 22:06:44 | Mindig 4 külön cella, pályán belüli forma; négy forgatás után eredeti orientáció (egy parametrizált eset, nem 7 külön F-ID) | Mind a hét alakzat: 4 külön cella minden orientációban, nincs y-eltolás, 4 forgatás után eredeti alak. | [napló](../reports/functional/api35/F-023.txt) · kép [1](../reports/functional/api35/F-023_10_I-rot2.png) [2](../reports/functional/api35/F-023_11_I-rot3.png) [3](../reports/functional/api35/F-023_12_I-rot4.png) [4](../reports/functional/api35/F-023_13_T-rot1.png) |
| F-024 | PASS | P1 | 21:21:23 | Az I alsó cellája y=23; nincs átfedés vagy pálya alá jutás | Az I alsó cellája y=23. | [napló](../reports/functional/api35/F-024.txt) · kép [1](../reports/functional/api35/F-024_1_before.png) [2](../reports/functional/api35/F-024_2_after.png) |
| F-025 | PASS | P1 | 21:21:32 | A legalsó aktív cella y=19; az akadály y=20-on megmarad | A legalsó aktív cella y=19, az akadály megmaradt. | [napló](../reports/functional/api35/F-025.txt) · kép [1](../reports/functional/api35/F-025_1_before.png) [2](../reports/functional/api35/F-025_2_after.png) |
| F-026 | PASS | P1 | 21:21:40 | Nincs érvénytelen pozíció; ugyanaz az alakzat egyszer, 12 ponttal számolódik el (B2) | Egyszeri elszámolás: 12 pont, 4 rögzített cella. | [napló](../reports/functional/api35/F-026.txt) · kép [1](../reports/functional/api35/F-026_1_after.png) |
| F-027 | PASS | P1 | 21:21:49 | Az alakzat lefelé halad, a pálya alján rögzül, következő alakzat jön | y=17→21 lépésenként esett, rögzült, a következő alakzat megjelent. | [napló](../reports/functional/api35/F-027.txt) · kép [1](../reports/functional/api35/F-027_1_locked.png) |
| F-028 | PASS | P1 | 21:22:00 | T jelenik meg a pályán, a Next az új tartalékkal frissül | A T lépett a pályára, a Next az O tartalékra frissült. | [napló](../reports/functional/api35/F-028.txt) · kép [1](../reports/functional/api35/F-028_1_next-before.png) [2](../reports/functional/api35/F-028_2_next-after.png) |
| F-029 | PASS | P1 | 21:22:09 | 1 sor eltűnik, Lines=1, Score=112 (100+12), Level=1 (B2) | Lines=1, Score=112, Level=1. | [napló](../reports/functional/api35/F-029.txt) · kép [1](../reports/functional/api35/F-029_1_before.png) [2](../reports/functional/api35/F-029_2_after.png) |
| F-030 | PASS | P1 | 21:22:19 | 2 sor eltűnik, Lines=2, Score=312, Level=1 (B2) | Lines=2, Score=312, Level=1. | [napló](../reports/functional/api35/F-030.txt) · kép [1](../reports/functional/api35/F-030_1_before.png) [2](../reports/functional/api35/F-030_2_after.png) |
| F-031 | PASS | P1 | 21:22:28 | 3 sor eltűnik, Lines=3, Score=712, Level=1 (B2) | Lines=3, Score=712, Level=1. | [napló](../reports/functional/api35/F-031.txt) · kép [1](../reports/functional/api35/F-031_1_before.png) [2](../reports/functional/api35/F-031_2_after.png) |
| F-032 | PASS | P1 | 21:22:37 | 4 sor eltűnik, Lines=4, Score=1512, Level=1 (B2) | Lines=4, Score=1512, Level=1. | [napló](../reports/functional/api35/F-032.txt) · kép [1](../reports/functional/api35/F-032_1_before.png) [2](../reports/functional/api35/F-032_2_after.png) |
| F-033 | PASS | P1 | 21:22:46 | Nincs sortörlés; Lines=0, Score=12; hiányos sor megmarad (B2) | Nincs sortörlés: Lines=0, Score=12, a rés megmaradt. | [napló](../reports/functional/api35/F-033.txt) · kép [1](../reports/functional/api35/F-033_1_before.png) [2](../reports/functional/api35/F-033_2_after.png) |
| F-034 | PASS | P1 | 21:22:55 | y=20 sor törlődik; (4,10)→(4,11); (4,22) helyben marad | Egy sor törölve; (4,10)→(4,11), (4,22) helyben maradt. | [napló](../reports/functional/api35/F-034.txt) · kép [1](../reports/functional/api35/F-034_1_before.png) [2](../reports/functional/api35/F-034_2_after.png) |
| F-035 | PASS | P1 | 21:23:05 | Score=12, Lines=0, Level=1 (B2) | Score=12, Lines=0, Level=1. | [napló](../reports/functional/api35/F-035.txt) · kép [1](../reports/functional/api35/F-035_1_before.png) [2](../reports/functional/api35/F-035_2_after.png) |
| F-036 | PASS | P1 | 21:23:14 | Lines=20, Level=2; pontváltozás=112 (B2) | Lines=20, Level=2, pontváltozás 112. | [napló](../reports/functional/api35/F-036.txt) · kép [1](../reports/functional/api35/F-036_1_before.png) [2](../reports/functional/api35/F-036_2_after.png) |
| F-037 | PASS | P1 | 21:23:23 | Lines=40, Level=3; pontváltozás=112 (B2) | Lines=40, Level=3, pontváltozás 112. | [napló](../reports/functional/api35/F-037.txt) · kép [1](../reports/functional/api35/F-037_1_before.png) [2](../reports/functional/api35/F-037_2_after.png) |
| F-038 | PASS | P1 | 21:23:32 | 179-nél Level=9, 180-nál 10; 200-nál is 10 (B2); a külön fixture nem egy folyamatos játékmenet bizonyítéka | 179 sornál Level=9, 180-nál 10, 200-nál 10. | [napló](../reports/functional/api35/F-038.txt) · kép [1](../reports/functional/api35/F-038_1_180.png) [2](../reports/functional/api35/F-038_2_200.png) |
| F-039 | FAIL | P1 | 21:23:42 | A tickek a szinttel gyorsulnak; forrásból javasolt periódus 650/595/155 ms, mérési tolerancia előre rögzítendő (B2) | **Medián tickidő: szint 1: 650 ms, szint 2: 667 ms (várt 595±40), szint 10: 652 ms (várt 155±40).** Az esés nem gyorsul. → BUG-03 | [napló](../reports/functional/api35/F-039.txt) · kép [1](../reports/functional/api35/F-039_1_level10.png) |
| F-040 | PASS | P2 | 21:24:15 | A 10 teljesen, olvashatóan jelenik meg; nincs levágott számjegy | A „10” mindkét számjegye teljesen látható (képernyőkép). | [napló](../reports/functional/api35/F-040.txt) · kép [1](../reports/functional/api35/F-040_1_level10.png) |
| F-041 | PASS | P1 | 22:07:11 | Az eseményekhez tartozó hangok hallhatók, nincs hangkezelési hiba; a bemenet/rendszermixer is ellenőrzött | Mozgás, forgatás, ejtés és sortörlés is 1-1 hanglejátszás-indítást adott; a médiahangerő 5/15, nem némított. Helyettesítő orákulum: emberi meghallgatás nem történt. | [napló](../reports/functional/api35/F-041.txt) |
| F-042 | PASS | P1 | 21:24:37 | Némításjelzés aktív, új effektek nem hallhatók; már lejátszott hang végét külön kezeljük | Némítás jelző aktív; mozgás/forgatás nem indított új hangot. | [napló](../reports/functional/api35/F-042.txt) · kép [1](../reports/functional/api35/F-042_1_muted.png) |
| F-043 | PASS | P2 | 21:24:48 | Jelzés kikapcsol, az új effektek újra hallhatók | Némítás kikapcsolva; az új bemenetek 2 hangindítást adtak. | [napló](../reports/functional/api35/F-043.txt) · kép [1](../reports/functional/api35/F-043_1_unmuted.png) |
| F-044 | PASS | P2 | 21:24:58 | Némítás megmarad, új eseményhang sem szól (B2) | Reset és új játék után is némítva; 0 hangindítás. | [napló](../reports/functional/api35/F-044.txt) |
| F-045 | PASS | P1 | 21:25:10 | A háttéridő alatt nem halad előre a játék, korábbi pont/pálya megmarad (B2) | Háttérben Paused; visszatérés után ugyanaz az activity, pont/sor/blokkok megmaradtak. | [napló](../reports/functional/api35/F-045.txt) · kép [1](../reports/functional/api35/F-045_1_home.png) [2](../reports/functional/api35/F-045_2_back.png) |
| F-046 | PASS | P1 | 22:07:25 | Megőrzött állapotból automatikusan folytatódik a játék a jelenlegi lifecycle-elvárás szerint (B2) | Visszatéréskor ugyanaz a pálya (rögzített blokkal), alakzat és oszlop, majd automatikus folytatás; Score=36, Lines=2. | [napló](../reports/functional/api35/F-046.txt) · kép [1](../reports/functional/api35/F-046_1_resumed.png) |
| F-047 | FAIL | P1 | 21:25:36 | App működik, a hang újranyitás után is hallható; korábbi játék mentése nem elvárás (B2) | **Back az activityt megsemmisítette, azonos folyamatban újranyitva az app működik, de 0 hangindítás.** → BUG-04 | [napló](../reports/functional/api35/F-047.txt) · kép [1](../reports/functional/api35/F-047_1_reopened.png) |
| F-048 | FAIL | P1 | 22:07:38 | GameOver állapot megjelenik; további játékbemenetek nem folytatják a játékot | **Időszakosan a játék ScreenClearing állapotban ragad.** 13 futásból 2 elakadt (az első teljes futás 8 s, egy ismétlés 20 s várakozással); a képek és az utolsó napló sikeres futásból valók (kb. 3,1 s). → BUG-05 | [napló](../reports/functional/api35/F-048.txt) · kép [1](../reports/functional/api35/F-048_1_gameover.png) · hibás futások: [első](../reports/functional/api35/reruns/F-048_first-run_8s-limit.txt), [ismétlés](../reports/functional/api35/reruns/F-048_run4.txt) |
| F-049 | PASS | P1 | 22:07:52 | Tiszta új játék, Score=0, Lines=0, Level=1; nincs régi blokk (B2) | GameOver után Reset: tiszta új játék, 0 pont, 0 sor, szint 1, az új alakzat megjelent. Egy futásban az előfeltétel (GameOver) a BUG-05 elakadás miatt nem állt elő; az a futás itt nem értékelhető. | [napló](../reports/functional/api35/F-049.txt) · kép [1](../reports/functional/api35/F-049_1_newgame.png) · [elakadt futás](../reports/functional/api35/reruns/F-049_gameover-hang.txt) |
| F-050 | PASS | P2 | 22:08:10 | Helyi óra/percek helyesek, a kijelzés legkésőbb 2 s-on belül frissül; villogó kettőspont nem módosítja az időt | A kijelzett óra a futás elején 22:59 = eszközidő, a percváltás után 2 s-mal 23:00; gépi ellenőrzés sikeres. Az emulátor óráját a teszt előtt kézzel XX:59:30-ra állítottuk. | [napló](../reports/functional/api35/F-050.txt) · kép [1](../reports/functional/api35/F-050_1_before.png) [2](../reports/functional/api35/F-050_2_after.png) |

## 4. Futási megjegyzések, megbízhatóság

- **Két futási kör:** a teljes F-001–F-057 futás után egy független MI-ellenőrzés gyenge ellenőrzéseket talált. F-016, F-018, F-023, F-041, F-046, F-048, F-049 és F-050 tesztjét szigorítottuk és 2026.12.04. este újrafuttattuk; a táblázat és a naplók ezekre az újabb futásokra vonatkoznak. A mellékelt tesztforrás a legutóbbi változat; a többi eset kódjának lényege nem változott.
- **Korábbi tesztjavítások:** F-027 mintavételi hibája, az activity-indítás várakozása, F-051 mérőmódszere, F-050 óraolvasása (elavult akadálymentességi gyorsítótár és háttérszámjegyek). Ezek a teszt hibái voltak.
- **Időszakos elakadás (BUG-05):** F-048 13 futásból 2-szer, az F-049 előfeltétele 8 futásból 1-szer ragadt ScreenClearing állapotban. F-016 egy korai, kevesebb bemenetes futásban 1,5 s után még animált (naplója nem maradt meg). F-055 egy 25 körös előzetes sorozatban nem akadt el, a teljes futásban a 22. körben igen.
- **F-016 bemeneti sorrend:** a váltott sorrendű tesztváltozatban az utolsó ejtés időnként az animáció után ment ki, és szabályosan lerakta a következő alakzatot (124 pont = 112 + 12): [naplók](../reports/functional/api35/reruns/) (`F-016_interleaved_run0–5`, `F-016_taps-after-animation`). Ez a teszt időzítési hibája; a végső változat az 5 ejtést küldi először, és ellenőrzi, hogy mind az animáció alatt ment ki (`F-016.txt` + `F-016_run1–5`).
- **Betűméret:** az 1,3× megjelenési próba után a betűméret beállítva maradt, ezért az esti első újrafuttatási kör 1,3×-os volt. A táblázat nyolc esetét ezután 1,0× betűmérettel megismételtük; az `F-048_run6–11`, `F-049_run1–6` és `F-049_gameover-hang` ismétlés-naplók 1,3×-os futásból valók (csak állapotellenőrzések).
- **Óraállítás:** F-050-hez az emulátor óráját kézzel XX:59:30-ra állítottuk, majd visszakapcsoltuk az automatikus időt. A táblázat „Kezdés” időpontjai a futtató gép órája szerintiek; a logcat az emulátor óráját mutatja, amely az F-050 futásnál (és a korábbi F-056–F-057 naplóknál) a kézi állítás miatt eltér.
- **Eltérések a specifikációtól:** videófelvétel nem készült (F-011, F-016, F-027, F-045), helyette állapot-mintavétel és képernyőképek; F-027 az (5,17), F-028 az (5,21) helyzetből indult az R helyett.
- Egy korábbi, egymagos emulátoros próbafutást nem számoltunk be.
- A hangesetek azt igazolják, hogy az alkalmazás elindított-e lejátszást; a hallhatóságot nem.

## 5. Kiegészítő hibapróbák (nem részei az 50 esetnek)

| ID | Próba | Eredmény | Megfigyelés | Hiba |
|---|---|---|---|---|
| F-051 | Drop a Reset utáni első tick előtt | FAIL | Egy háttérszál folyamatosan egy magot terhel (281 tick / 3 s, előtte 0). | BUG-02 |
| F-052 | Ugyanez ismételve | FAIL | A 4. korai Drop után a játék végleg megállt (4 magos eszköz). | BUG-02 |
| F-053 | Játékos által szüneteltetett játék, Home, visszatérés | FAIL | A játék magától Running lett. | BUG-07 |
| F-054 | Elforgatás futó játékban | FAIL | Fekvő nézetben a 8 vezérlőfeliratból 3 látszik, a játékgombok eltűnnek; visszaforgatás után nincs hang. Pont/pálya megmaradt. | BUG-08, BUG-04 |
| F-055 | Balra gomb nyomva tartása sortörlés közben, 25 kör | FAIL | A 22. körben a játék LineClearing állapotban ragadt. | BUG-05 |
| F-056 | Home a sortörlés animációja alatt | FAIL | A játék a háttérben futott tovább (az alakzat 5 s alatt lejjebb esett). | BUG-06 |
| F-057 | Két akció közvetlen, egymás utáni `dispatch` hívása, 200× (szürkedobozos, nem érintés) | FAIL | 199 esetben az egyik akció hatása elveszett. | BUG-05 |

Megjelenési próbák (képernyőkép): [rendszer sötét téma](../reports/functional/appearance-dark/F-058_1_appearance.png) – fehér feliratok világos háttéren (BUG-10); [1,3× betűméret](../reports/functional/appearance-font130/F-058_1_appearance.png) – a Next előnézet az órára lóg (BUG-11). Akadálymentességi fa: [uiautomator dump](../reports/functional/accessibility-uiautomator-api35.xml) (BUG-09).

## 6. Másodlagos környezet (API 21)

| Eset | Eredmény | Megfigyelés |
|---|---|---|
| F-001 | FAIL | Indításkor `android.content.res.Resources$NotFoundException` a `GameScreen.kt:168` sorban; [Logcat](../reports/functional/api21/F-001.logcat.txt); ismételt indítás: [Logcat](../reports/functional/api21/F-001_launch-crash.logcat.txt), [képernyőkép](../reports/functional/api21/F-001_launch.png). → BUG-01 |
| F-002, F-004, F-005, F-007, F-009, F-017, F-024, F-029, F-042, F-046 | BLOCKED | Az alkalmazás nem indul el, az esetek nem végezhetők el. |

## 7. Kilépési feltételek

| Feltétel (tesztterv) | Teljesült? |
|---|---|
| Legalább 50 különálló eset végrehajtva PASS/FAIL értékeléssel | Igen (50, automatizált futás emulátoron) |
| Másodlagos környezet alappróbái lefutottak | Nem: BUG-01 miatt 1 FAIL, 10 BLOCKED |
| Minden hibához reprodukálható bejelentés és bizonyíték | A [hibajegyzék](Compose_Tetris_Hibajegyek.md) elkészült; a GitLab-issue-k rögzítése a csapat feladata |
| Eredmények összesítése és tesztjelentés | [Végső riport](Compose_Tetris_Vegso_Riport.md) |
