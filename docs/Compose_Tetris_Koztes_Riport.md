# Köztes riport – Compose Tetris

## 1. Dokumentumadatok

| Adat | Érték |
|---|---|
| Dokumentumazonosító | ALPHA-TETRIS-KR-002 |
| Verzió | 1.5 |
| Dátum, beszámolási fordulónap | 2026.11.01. |
| Állapot | M2 köztes beszámoló |
| Dokumentumformátum | Markdown (`.md`) |
| Tantárgy és félév | Szoftvertesztelés gyakorlat, 2026/2027. I. félév |
| Csapat | ALPHA, IN1091LA8 |
| Riportfelelős / koordinátor | Szabó Larion / Komáromi Norbert László |
| Dokumentumfeladat és becslés | [#8 – Köztes riport](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8), 36 személyóra; GitLab estimate: 4d 4h, címke: `estimate:36h` |
| Mérföldkő | [M2 – Köztes riport és tesztelési előrehaladás](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/milestones/2) |
| Riport és verziókövetés | [GitLab-fájl](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/blob/feature/koztesriport/docs/Compose_Tetris_Koztes_Riport.md), [fájltörténet](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/commits/feature/koztesriport/docs/Compose_Tetris_Koztes_Riport.md), [!2 merge request](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2) |

### 1.1. Vizsgált szoftver

[Compose Tetris](https://github.com/vitaviva/compose-tetris/tree/234416c455cd0b5524b7f2a7e91aaa9f6206457a), Kotlin és Jetpack Compose alapú Android-alkalmazás. Vizsgált upstream commit: `234416c455cd0b5524b7f2a7e91aaa9f6206457a`. A két projektfeladat statikus kódelemzés és funkcionális tesztelés; a JUnit-csomag kiegészítő logikai ellenőrzés.

### 1.2. Csapattagok

| Csapattag | Tervezett felelősség |
|---|---|
| Acsai Gergő | Statikus elemzés, sortörlési és pontozási vizsgálatok. |
| Bartl Bálint | Környezet, build- és verzióazonosítás, eszközös elemzés. |
| Juhász Ferenc Márk | Funkcionális esetek, mozgatás, forgatás és ütközés. |
| Kamarás Levente | Funkcionális végrehajtás, állapotváltások és életciklus. |
| Komáromi Norbert László | Koordináció, kapcsolattartás, projektkövetés és dokumentumreview. |
| Szabó Larion | Köztes riport, metrikák, hang- és kijelzővizsgálatok. |

A részletes munkamegosztás a [teszttervben](Compose_Tetris_Tesztterv.md) szerepel. Az MI-segédlet használatát a [kiegészítő munkanyag](Compose_Tetris_Kiegeszitesek.md) dokumentálja.

### 1.3. Verziótörténet

| Verzió | Dátum | Változás |
|---|---|---|
| 1.0-tervezet | 2026.10.09. | Első mérési eredmények és teszttervi előrehaladás összesítése. |
| 1.1 | 2026.11.01. | JUnit, build, Lint/Detekt és kontrollok újrafuttatása; részletes futási mellékletek. Mérési alapcommit: [d860f486](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/commit/d860f4862f68203393729d2028658a8dc6206e01). |
| 1.2 | 2026.11.01. | M2 köztes beszámoló végleges szerkezete; a telefonos végrehajtás M3-ra ütemezése. |
| 1.3 | 2026.11.01. | Ellenőrzés a hivatalos formai és tartalmi kiírás alapján; dokumentumadatok tagolása az oktatói minta szerint; az issue, a becslés és a fájllink ellenőrzése. |
| 1.4 | 2026.11.01. | Kódlefedettségi fejezet (4.5.) hozzáadása az oktatói mintához hasonló táblázatokkal: mérési hatókör, lefedettségi arányok, lefedett és összes elemek, egységteszt-sikerarány. A lefedettségi értékek az Android Studio lefedettségmérő paneljén végzett mérésből származnak. |
| 1.5 | 2026.12.04. | Utólagos megjegyzés: a hivatkozott jegyzőkönyv fájl már az M3 eredményeket tartalmazza; az M2 tartalom nem változott. |

### 1.4. Alkalmazott formai előírások

A riport a [08. gyakorlat köztesriport-kiírása](https://okt.inf.szte.hu/tesztalap/gyakorlat/gyakp3/#koztes-riport) és a hozzá kapcsolt [oktatói minta](https://okt.inf.szte.hu/tesztalap/gyakorlat/Intermediate_report/) alapján készült. A [kurzuskövetelmények](https://okt.inf.szte.hu/tesztalap/gyakorlat/kovetelmenyek/) szerinti Markdown-formátumot használjuk. A dokumentum feladata a #8 issue, benne 36 órás becsléssel és a riport fájlhivatkozásával; a visszahivatkozás a fenti dokumentumadatok között szerepel.

## 2. Vezetői összefoglaló

Az ALPHA csapat a Compose Tetris alkalmazás statikus kódelemzését és funkcionális tesztelését végzi. A köztes időszakban összeállítottuk a teszttervet, az 50 esetes funkcionális specifikációt, a build- és tesztkörnyezet leírását, valamint az első statikus elemzést. A játéklogikát kiegészítő egység- és integrációs tesztcsomag ellenőrzi.

A november 1-jei futásban **87/87 JUnit-teszt sikeres**, a debug build elkészült. Az Android Lint 23 figyelmeztetést és 0 hibát, a Detekt 101 jelzést adott. Tíz kiválasztott eszköztalálat részletes szakmai értékelése és öt kézi kódáttekintési hibajelölt dokumentálása megtörtént. A nyers eredmények és a tesztenkénti jegyzőkönyv a GitLab-repóban elérhetők.

**A telefonon végrehajtandó funkcionális tesztek a köztes időszakban még nem futottak le.** Az 50 eset előfeltételeit, bemeneteit, lépéseit és elvárt eredményeit kidolgoztuk. A telefonos vagy megfelelően dokumentált emulátoros végrehajtás a következő, M3 szakasz feladata. Az eredeti, M2-re tervezett első 25 eszközös futást M3-ra ütemeztük át; ez a módosítás az előrehaladási és eltérési fejezetben szerepel.

## 3. Elvégzett feladatok

| Feladat | Elkészült projekttermék | Követés |
|---|---|---|
| Teszttervezés | [Aktualizált tesztterv](Compose_Tetris_Tesztterv.md): hatókör, kockázatok, technikák, ütemezés, felelősök. | [#1](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/1) |
| Környezet és verzióazonosítás | [Környezeti riport](Compose_Tetris_Kornyezet.md), forrás- és eszközmanifest, sikeres build és APK-hash. | [#3](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/3) |
| Statikus elemzés | [Statikus riport](Compose_Tetris_Statikus_Elemzes.md), Lint/Detekt XML és HTML, 124 jelzés listája, tíz részletes értékelés. | [#4](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/4) |
| Funkcionális tervezés | [50 részletes teszteset](Compose_Tetris_Funkcionalis_Tesztek.md), reprodukálható tesztállapotok és végrehajtási sorrend. | [#5](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/5) |
| Automatizált ellenőrzés | [Egység- és integrációs riport](Compose_Tetris_Egysegtesztek.md), [87 kitöltött esetszintű eredmény](../reports/unit/test-cases.md). | [#7](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/7) |
| Köztes dokumentáció és ellenőrzés | Jelen riport, [követelménykövetés](Compose_Tetris_Kovetelmenyek.md), [technikai dokumentumellenőrzés](Compose_Tetris_Dokumentumfelulvizsgalat.md), GitLab-hivatkozások. | [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8), [#9](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/9) |

A telefonos végrehajtás [#6 feladata](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/6) a következő szakaszban folytatódik. Az alkalmazás forrása a GitHub-projektben és a helyi munkapéldányban marad; a GitLabon az órához szükséges dokumentációt és eredményeket tároljuk.

## 4. Elért eredmények

### 4.1. Mérési alap és reprodukálhatóság

| Adat | Érték / bizonyíték |
|---|---|
| Vizsgált upstream commit | `234416c455cd0b5524b7f2a7e91aaa9f6206457a` |
| Forrásazonosság | 42/42 main fájl egyezik a GitHub-verzióval és a tesztelt másolattal; [forrásmanifest](../reports/environment/source-manifest.json). |
| JUnit-futás | 2026.11.01. 16:57:49–16:57:50 UTC, azaz 17:57:49–17:57:50 budapesti idő. |
| Build | Sikeres, 40 feladat végrehajtva, 49 másodperc; [buildnapló](../reports/environment/gradle-verification-20261101.log). |
| Elkészült debug APK SHA-256 | `9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5` |
| Eredményösszesítő | [run-summary.json](../reports/run-summary.json); [korábbi alapmérés](../reports/run-summary-20261009.json). |

A buildet `--rerun-tasks` kapcsolóval futtattuk, ezért a november 1-jei eredmény tényleges újrafuttatásból származik. A saját tesztforrásokat a [tesztforrás-manifest](../reports/unit/test-source-manifest.json) azonosítja.

### 4.2. Egység- és integrációs tesztek

| Tesztréteg | Futás | Sikeres | Sikertelen / hiba / kihagyott |
|---|---:|---:|---|
| Logikai egységtesztek | 64 | 64 | 0 / 0 / 0 |
| ViewModel-integráció | 22 | 22 | 0 / 0 / 0 |
| Eredeti infrastruktúrapróba | 1 | 1 | 0 / 0 / 0 |
| **Összesen** | **87** | **87** | **0 / 0 / 0** |

A tesztek a mozgatást, forgatást, ütközést, alakzatszerződéseket, sortörlést, pontozást, szinthatárokat és játékállapot-váltásokat ellenőrzik. A parametrizált esetek külön futások. A [tesztenkénti lista](../reports/unit/test-cases.md), a [JUnit XML-ek](../reports/unit/xml/) és a [HTML jelentés](../reports/unit/html/index.html) tartalmazza a részletes eredményeket. Az ellenőrzött állítások mind teljesültek; a JVM-tesztek hatóköre nem terjed ki a telefon kijelzőjére, hangjára és Android-életciklusára. A kódlefedettség mérésének hatókörét és eredménytábláit a 4.5. fejezet tartalmazza.

### 4.3. Statikus elemzés

| Vizsgálat | Eredmény | Bizonyíték |
|---|---|---|
| Android Lint | 23 warning, 0 error | [XML](../reports/static/lint-results-debug.xml), [HTML](../reports/static/lint-results-debug.html) |
| Detekt | 101 jelzés | [XML](../reports/static/detekt.xml), [HTML](../reports/static/detekt.html) |
| Detekt kontrollminták | Pozitív: 2 jelzés; negatív: 0 jelzés | [Pozitív XML](../reports/static/calibration-positive.xml), [negatív XML](../reports/static/calibration-negative.xml) |
| Részletes szakmai értékelés | 10 kiválasztott találat, 5 külön kódáttekintési hibajelölt | [SA-001…010 és MA-001…005](Compose_Tetris_Statikus_Elemzes.md) |

A [teljes találatlista](../reports/static/findings.md) 124 eszközjelzést tartalmaz. A jelzések ismétlődhetnek és stiláris eltéréseket is tartalmaznak; a nyers darabszám nem azonos a különálló hibák számával. A Detekt 2-es kilépési kódja a találati küszöb túllépését jelenti, az elemzés és a riportkészítés megtörtént. A típusfeloldás nélküli futás korlátait a részletes riport rögzíti.

A következő szakaszban a találatok súlyosságát, a téves pozitívokat és az öt kézi hibajelölt következményeit vizsgáljuk tovább. A végső statikus feladat tíz súlyos szabálysértésének teljesítését az M3 riportban értékeljük; a most részletezett tíz jelzés között kisebb hatású és téves pozitív találat is szerepel.

### 4.4. Telefonos funkcionális tesztelés köztes állapota

*(M2-állapot. A lent hivatkozott jegyzőkönyv fájl 2026.12.04. óta az M3 eredményeket tartalmazza.)* **Telefonos tesztvégrehajtás még nem történt.** A [november 1-jei ADB-lista](../reports/environment/devices-20261101.txt) nem tartalmaz csatlakoztatott eszközt. Az F-001…F-050 katalógus a következő szakasz végrehajtási alapja: 50 megtervezett eset, 0 végrehajtott telefonos eset. A részletes [köztes állapotjelentés](Compose_Tetris_Funkcionalis_Jegyzokonyv.md) az aktuális állapotot, a tesztcsoportokat és az ütemezést foglalja össze. Az esetek státusza tervezett; ez nem sikertelen teszteredmény.

### 4.5. Kódlefedettség

A kódlefedettség azt mutatja meg, hogy az alkalmazás fő forráskódjának mekkora részét futtatják végig a JUnit-tesztek. A mérést az Android Studio (Meerkat 2024.3.1 Patch 2) lefedettségmérőjével végeztük 2026.11.01-jén, 20:57-kor (budapesti idő), a csapat GitHub-tárolójának `master` ágán lévő változaton (`software/compose-tetris`). A `com.jetgame.tetris.logic` csomag tesztjeit Gradle-lel futtattuk (`:app:testDebugUnitTest --tests com.jetgame.tetris.logic.*`); a futás sikeres volt. Az `ExampleUnitTest` infrastruktúrapróba külön futott (1/1 sikeres), alkalmazáskódot nem érint, ezért a lefedettséget nem módosítja. A táblázatok az oktatói minta szerkezetét követik; a mintában szereplő számok másik projekt adatai. A százalékok a mérőpanel darabszámaiból számolt, egy tizedesre kerekített értékek.

**Mérési hatókör (a 42 egyező fő forrásfájl közül a Kotlin-forrásfájlok)**

| Terület | Csomag | Kotlin-forrásfájlok | Ellenőrző tesztek |
|---|---|---:|---|
| Teljes projekt | `com.jetgame.tetris` és alcsomagjai | 14 | 87 futás |
| Játéklogika | `com.jetgame.tetris.logic` | 4 | 86 futás (minden tesztosztály, az `ExampleUnitTest` kivételével) |
| Felhasználói felület | `com.jetgame.tetris.ui` és `com.jetgame.tetris.ui.theme` | 9 | nincs közvetlen JVM-teszt |
| Gyökércsomag | `com.jetgame.tetris` (`MainActivity`, a generált `BuildConfig`) | 1 | nincs közvetlen JVM-teszt |

**Lefedettségi arányok**

| Terület | Osztálylefedettség | Metóduslefedettség | Sorlefedettség |
|---|---:|---:|---:|
| Teljes projekt | 35,4 % | 37,2 % | 21,9 % |
| Játéklogika | 87,5 % | 87,1 % | 77,4 % |
| Felhasználói felület (`ui` és `ui.theme`) | 0,0 % | 0,0 % | 0,0 % |
| Gyökércsomag | 0,0 % | 0,0 % | 0,0 % |

**Lefedett és összes elem**

| Terület | Osztályok | Metódusok | Sorok |
|---|---:|---:|---:|
| Teljes projekt | 28 / 79 | 54 / 145 | 199 / 907 |
| Játéklogika | 28 / 32 | 54 / 62 | 199 / 257 |
| Felhasználói felület (`ui` és `ui.theme`) | 0 / 44 | 0 / 78 | 0 / 639 |
| Gyökércsomag | 0 / 3 | 0 / 5 | 0 / 11 |

**Egységteszt-sikerarány:** 100% (87/87 sikeres futás, 0 sikertelen / hiba / kihagyott; a 4.2. fejezet szerinti november 1-jei futás alapján).

A játéklogikai csomag lefedettsége magas: a 32 osztályból 28, a 257 sorból 199 fut le a tesztek alatt, az ágak (branch) lefedettsége 80,6% (116/144). A csomagban a legalacsonyabb értékű elemek a `StatusBarUtil` (0% sor), a `SoundUtil` (30% sor) és a `GameViewModel` (72% sor); a hang- és állapotsáv-kezelő segédosztályok Android-függők, ezeket a JVM-tesztek nem, vagy csak részben fedik. A teljes projekt értéke (21,9% sor) azért alacsony, mert a felhasználói felület 639 sora és a belépési pont a JVM-tesztek hatókörén kívül esik; a teljes projekt ágainak lefedettsége 39,2% (116/296). Ezeket a területeket a telefonos funkcionális tesztek hivatottak ellenőrizni. A sikerarány nem azonos a lefedettséggel: azt mutatja meg, hogy a lefuttatott tesztek közül mennyi teljesült, azt viszont nem, hogy a kód mekkora részét érintették.

## 5. Ráfordított idő és egyéb erőforrások

| Nyilvántartás | Tervezett ráfordítás | A fordulónapig rögzített ráfordítás |
|---|---:|---|
| Teljes projekt munkacsomagjai | 242 személyóra | A feladatalapú terv a [teszttervben](Compose_Tetris_Tesztterv.md) szerepel. |
| Köztes riport, #8 | 36 személyóra | A #8 feladathoz külön spent-time adat nem szerepel; az ismert ráfordítás a kapcsolódó MR-hez tartozik. |
| Kapcsolódó !2 MR | GitLab estimate: 80 óra | **17 óra 12 perc**, a [rögzített időbejegyzés](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2#note_337617) alapján. |

A 17 óra 12 perc a GitLabban jelenleg nyilvántartott MR-ráfordítás. Nem személyenkénti bontás és nem a teljes projekt összes munkaideje. Az MR és az issue-k egymással átfedő időadatait egyszer számítjuk be. A korábbi, nem hitelesített visszabecslést nem használjuk tényleges ráfordításként.

Felhasznált erőforrások: Windows fejlesztői gép; JDK 17; Gradle 7.3-rc-1; AGP/Lint 7.1.2; Kotlin 1.6.10; Compose 1.1.1; Android SDK API 32 és build-tools 30.0.3; Detekt 1.23.8; JUnit 4.13.2 és coroutines-test 1.6.0; Android Studio Meerkat 2024.3.1 Patch 2 (lefedettségmérés); GitHub, GitLab, Markdown és MI-segédlet. A verziókat a [környezeti riport](Compose_Tetris_Kornyezet.md), a beszerzési adatokat a [tool-manifest](../reports/environment/tool-manifest.json) tartalmazza. Külön pénzügyi költség nincs dokumentálva. A build 49 másodperce és a tesztek futási idői gépidők.

## 6. Előrehaladás a tesztterv alapján

| Munkacsomag | M2-re elért állapot | Következő szakasz |
|---|---|---|
| Forrás és buildkörnyezet | Verzióazonosítás, 42/42 fájlegyezés, sikeres build. | Androidos végrehajtási környezet biztosítása. |
| Statikus elemzés | Két eszköz futása, nyers riportok, tíz értékelt találat, kontrollminták. | További minősítés, hibajelöltek ellenőrzése és végső elemzés. |
| Funkcionális tervezés | Mind az 50 teszteset részletesen kidolgozva. | Futtatás és bizonyítékmentés. |
| Kiegészítő JUnit-csomag | 87/87 sikeres futás, teljes eredménymelléklet, kódlefedettségi mérés. | Változtatások utáni regressziós újrafuttatás. |
| Telefonos végrehajtás | Még nem indult el. | M3: első prioritásos 25 eset, majd a teljes 50-es katalógus. |
| Köztes riport | Elkészült, a mérési eredményekkel és az eltérések indoklásával. | November 2-i bemutató; az eredmények továbbvezetése az M3 riportba. |

A köztes szakaszban a forrás-, tervezési és eszközös vizsgálati munkákra összpontosítottunk. Az eredeti M2-es, 25 Androidos végrehajtásra vonatkozó belső cél M3-ra került. A két kiválasztott projektfeladat – statikus és funkcionális tesztelés – változatlan.

## 7. Eddigi és várható eltérések, indoklás

| Eltérés | Indoklás | Kezelés |
|---|---|---|
| Telefonos tesztek átütemezése | Eszközös futás még nem történt. | A specifikáció M2-ben elkészült; a végrehajtás M3-ban következik. Emulátor használata is tervezett. |
| Kiegészítő JUnit és dokumentumellenőrzés | A játéklogika és a riportok ellenőrizhetőségét külön munkacsomagok támogatják. | Az eredeti 226 órás terv 12 + 4 órával, 242 személyórára módosult; ez tervezett többlet. |
| Dokumentáció véglegesítésének időpontja | A riport véglegesítése és az új mérések 2026.11.01. délután történtek, a nyilvános menetrend szerinti 08:00 feltöltési időpont után. | A menetrendi dátumot változatlanul rögzítjük; a csoportra érvényes CooSpace-rendelkezés az irányadó. |

Várható további eltérés a funkcionális végrehajtás 14 órás keretének módosítása, ha a tesztállapotok előállítása, a bizonyítékmentés vagy a két Android-verziós ellenőrzés több időt igényel. A statikus találatok végső minősítése a további elemzés eredményétől függ. Ezeket a következő szakaszban a feladatok ráfordításával együtt vezetjük tovább.

## 8. Következő szakasz és menetrend

| Tevékenység | Időpont / belső cél | Felelős a tesztterv szerint |
|---|---|---|
| Köztes riport bemutatása | **2026.11.02., hétfői gyakorlat** | Csapat, koordináció: Komáromi Norbert László |
| Androidos eszköz vagy emulátor biztosítása, telepítés és próba | November 2–4. | Bartl Bálint, Kamarás Levente |
| Első prioritásos 25 funkcionális eset | November 8-ig, az eszköz biztosítását követően | Juhász Ferenc Márk, Kamarás Levente |
| Teljes 50-es katalógus és API 21 alappróba | November 14-ig | Tesztelők a tesztterv munkamegosztása szerint |
| Visszaellenőrzés és regresszió | November 15–21. | Az érintett területek tesztelői |
| Dokumentumreview és statikus elemzés folytatása | November 16-i, illetve november 23-i gyakorlati témához kapcsolódva | Komáromi Norbert László; Acsai Gergő, Bartl Bálint |
| Végső riport összeállítása | Belső cél: november 30. | Szabó Larion, Komáromi Norbert László |
| Végső riport és projekttermékek feltöltése | **2026.12.06. 08:00, Europe/Budapest** | Csapat |

A külső határidők alapja a [féléves menetrend](https://okt.inf.szte.hu/tesztalap/menetrend/); a november 4/8/14/21/30. dátumok belső tervezési célok. A riport felépítése a [köztesriport-kiírást](https://okt.inf.szte.hu/tesztalap/gyakorlat/gyakp3/) és az [oktatói mintát](https://okt.inf.szte.hu/tesztalap/gyakorlat/Intermediate_report/) követi. A követelmények és fejezetek megfeleltetése a [követelménykövetésben](Compose_Tetris_Kovetelmenyek.md) található.