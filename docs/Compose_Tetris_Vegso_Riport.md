# Végső riport – Compose Tetris

## 1. Dokumentumadatok

| Adat | Érték |
|---|---|
| Dokumentumazonosító | ALPHA-TETRIS-VR-001 |
| Verzió | 1.1 |
| Dátum | 2026.12.04. |
| Tantárgy és félév | Szoftvertesztelés gyakorlat, IN1091LA8, 2026/2027. I. félév |
| Csapat | ALPHA |
| Dokumentumfeladat és becslés | Tesztterv szerinti keret: 18 személyóra. **KITÖLTENDŐ: végső riport GitLab-issue linkje, estimate és `estimate:18h` címke** |
| Verziókövetés | [fájltörténet](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/commits/feature/koztesriport/docs/Compose_Tetris_Vegso_Riport.md) |

### 1.1. Csapattagok

| Csapattag | Szerep a tesztterv szerint |
|---|---|
| Acsai Gergő (`@h446322`) | Statikus találatok; sortörlés, pontozás, szint |
| Bartl Bálint (`@h449633`) | Környezet, verzióazonosítás, statikus eszközök |
| Juhász Ferenc Márk (`@h469636`) | Mozgatás, forgatás, ütközés, ejtés |
| Kamarás Levente (`@h470575`) | Állapotváltások, szünet, életciklus |
| Komáromi Norbert László (`@h265679`) | Koordináció, kapcsolattartás, review |
| Szabó Larion (`@h377633`) | Hang, kijelző, metrikák, riportok |

### 1.2. Verziótörténet

| Verzió | Dátum | Leírás |
|---|---|---|
| 1.0 | 2026.12.04. | Végső riport: 50 végrehajtott funkcionális eset, hibapróbák, 11 súlyos szabálysértés, hibajegyzék. |
| 1.1 | 2026.12.04. | Független MI-ellenőrzés utáni javítások; 8 eset szigorított újrafuttatása. |

## 2. Vezetői összefoglaló

Az ALPHA csapat a nyílt forráskódú **Compose Tetris** Android-játékot vizsgálta statikus kódelemzéssel és funkcionális teszteléssel, kiegészítő JUnit-csomaggal.

- **Funkcionális tesztek (Android 15 emulátor):** 50 specifikált eset végrehajtva, **47 PASS, 3 FAIL** (94 %).
- **Kiegészítő hibapróbák:** 7 célzott eset, mind hibát mutatott.
- **Android 5.0 (a deklarált minimum):** az alkalmazás **indításkor összeomlik**.
- **Statikus elemzés:** Lint 23 warning/0 error, Detekt 101 jelzés (2026.11.01.); **11 súlyos szabálysértés** részletesen elemezve, ebből 2 kritikus.
- **JUnit:** 87/87 sikeres (2026.12.04-i ismétlés is).
- **Hibajegyzék:** 11 hiba (2 kritikus, 8 magas, 1 közepes).

A sikeres alapfunkciók (mozgatás, forgatás, ütközés, sortörlés, pontozás, szintszámítás) mellett a hibák a **platformkompatibilitásban, a konkurens állapotkezelésben, az életciklus-kezelésben és a felületben** koncentrálódnak. Az alkalmazás a vizsgált állapotában kiadásra nem javasolt, amíg a BUG-01 és BUG-02 nincs javítva.

A funkcionális futás **automatizált** volt, MI-segédlettel készített tesztkóddal; kézi, ember által végzett eszközös tesztelés nem történt (lásd 9. fejezet).

## 3. Tesztelési feladat

### 3.1. A vizsgált szoftver

[Compose Tetris](https://github.com/vitaviva/compose-tetris/tree/234416c455cd0b5524b7f2a7e91aaa9f6206457a): Kotlin 1.6.10, Jetpack Compose 1.1.1, minSdk 21, targetSdk 32. Vizsgált commit: `234416c455cd0b5524b7f2a7e91aaa9f6206457a`. Tesztelt debug APK SHA-256: `9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5`. A termékkódot nem módosítottuk.

### 3.2. Célok és megközelítés

Működési hibák és kódminőségi problémák feltárása, különösen mozgatás, forgatás, ütközés, sortörlés, pontozás és állapotkezelés területén.

| Munkaág | Megközelítés | Technikák |
|---|---|---|
| Kódalapú | Statikus elemzés | Android Lint, Detekt, MI-ügynökös kódáttekintés; kiegészítő JUnit és lefedettségmérés |
| Nem kódalapú | Funkcionális tesztelés | Ekvivalenciaparticionálás, határérték-elemzés, állapotátmenet-tesztelés, tapasztalatalapú próbák |

### 3.3. Be- és kilépési feltételek teljesülése

| Feltétel | Állapot |
|---|---|
| Azonosított commit, build, működő eszközök | Teljesült |
| Eszközkonfiguráció próbája ismert hibán | Detekt: teljesült; Lint külön kontroll: nem készült |
| Legalább 10 súlyos szabálysértés elemzése | Teljesült (11) |
| Legalább 50 funkcionális eset PASS/FAIL értékeléssel | Teljesült (50, automatizált) |
| Másodlagos környezet alappróbái | **Nem teljesült:** BUG-01 miatt 1 FAIL, 10 BLOCKED |
| Eszközriportok a repóban | Teljesült |
| Csapattársi felülvizsgálat | **KITÖLTENDŐ** (#9) |
| Hibák GitLab-bejelentése | Hibajegyzék kész; **KITÖLTENDŐ: issue-k felvétele** |

### 3.4. Tesztkörnyezet

Windows 11, JDK Temurin 17.0.20.1, Gradle 7.3-rc-1, AGP/Lint 7.1.2, Detekt CLI 1.23.8; Android Emulator 37.2.13 (API 35 és API 21, x86_64, 480×960); JUnit 4.13.2; AndroidJUnitRunner. Részletek: [környezeti riport](Compose_Tetris_Kornyezet.md).

## 4. Elkészült projekttermékek

| Projekttermék | Célja | Hely | Issue |
|---|---|---|---|
| Tesztterv | Hatókör, kockázatok, ütemterv | [Tesztterv](Compose_Tetris_Tesztterv.md) | [#1](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/1) |
| Környezeti riport | Reprodukálhatóság | [Környezet](Compose_Tetris_Kornyezet.md) | [#3](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/3) |
| Statikus riport | Eszköztalálatok, 11 súlyos szabálysértés | [Statikus elemzés](Compose_Tetris_Statikus_Elemzes.md), [nyers kimenetek](../reports/static/) | [#4](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/4) |
| Funkcionális specifikáció | 50 eset | [Specifikáció](Compose_Tetris_Funkcionalis_Tesztek.md) | [#5](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/5) |
| Végrehajtási jegyzőkönyv | Eredmények, bizonyítékok | [Jegyzőkönyv](Compose_Tetris_Funkcionalis_Jegyzokonyv.md), [bizonyítékok](../reports/functional/) | [#6](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/6) |
| Hibajegyzék | 11 hiba reprodukcióval | [Hibajegyek](Compose_Tetris_Hibajegyek.md) | **KITÖLTENDŐ** |
| Automatizált tesztek | JUnit és funkcionális futtató | [JUnit-riport](Compose_Tetris_Egysegtesztek.md), [87 eredmény](../reports/unit/test-cases.md), [funkcionális tesztforrás](../reports/functional/source/FunctionalTest.kt), [JUnit-források](../reports/unit/source/) | [#7](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/7) |
| Köztes riport | M2 állapot, lefedettség | [Köztes riport](Compose_Tetris_Koztes_Riport.md) | [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8) |
| Dokumentumellenőrzés | Következetesség | [Review-jegyzőkönyv](Compose_Tetris_Dokumentumfelulvizsgalat.md) | [#9](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/9) |

## 5. Elért eredmények

| Vizsgálat | Eredmény |
|---|---|
| Funkcionális esetek (API 35) | 50 végrehajtva: 47 PASS, 3 FAIL |
| Hibapróbák | 7/7 hibát mutatott |
| API 21 alappróba | 1 FAIL, 10 BLOCKED |
| JUnit | 87/87 PASS |
| Lint / Detekt | 23 warning, 0 error / 101 jelzés |
| Súlyos szabálysértés | 11 elemezve |
| Lefedettség (JUnit) | játéklogika 77,4 % sor, teljes projekt 21,9 % sor |

**Fő megállapítás:** a 87 sikeres JUnit-teszt mellett is maradtak kritikus hibák. A JVM-tesztek nem látják az Android-erőforrásokat, az életciklust, az elrendezést és az időzítést; ezeket az emulátoros futás tárta fel.

**Javaslatok, sorrendben:** (1) BUG-01 és BUG-02 javítása; (2) soros állapotkezelés (BUG-05, BUG-06) a `reduce` felbontásával együtt; (3) óra, hang, szünet (BUG-03, 04, 07); (4) elrendezés és akadálymentesség (BUG-08–11); (5) a funkcionális csomag újrafuttatása javítás után, API 21-en is.

## 6. Ráfordított idő és erőforrások

| Feladat | Tervezett (tesztterv) | Tényleges (személyóra) |
|---|---:|---|
| Tesztterv és felülvizsgálat | 18 | **KITÖLTENDŐ** |
| Környezet előkészítése | 12 | **KITÖLTENDŐ** |
| Statikus elemzés | 72 | **KITÖLTENDŐ** |
| Funkcionális tervezés | 36 | **KITÖLTENDŐ** |
| Funkcionális végrehajtás, hibajegyek | 14 | **KITÖLTENDŐ** |
| Visszaellenőrzés, regresszió | 20 | **KITÖLTENDŐ** |
| Köztes riport | 36 | **KITÖLTENDŐ** |
| Végső riport | 18 | **KITÖLTENDŐ** |
| Kiegészítő JUnit | 12 | **KITÖLTENDŐ** |
| Dokumentumfelülvizsgálat | 4 | **KITÖLTENDŐ** |
| **Összesen** | **242** | **KITÖLTENDŐ** |

A GitLabban 2026.11.01-ig igazoltan rögzített idő: **17 óra 12 perc** a [!2 merge requestnél](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2#note_337617). Ez nem a teljes projektidő. Gépi futásidő nem személyóra.

**Egyéb erőforrások:** Windows fejlesztői gép hardveres virtualizációval, Android SDK és emulátor, JDK, Gradle, Detekt, GitHub, egyetemi GitLab, MI-segédletek (ChatGPT, Claude Code). Külön pénzügyi költség nincs dokumentálva.

## 7. Kódalapú vizsgálatok eredményei

### 7.1. Eszközös elemzés

Lint: 12 GradleDependency, 7 UnusedResources, 4 egyéb. Detekt: 52 MagicNumber, 14 FunctionNaming, 13 NewLineAtEndOfFile, 4 LongMethod, 18 egyéb. A [124 jelzés](../reports/static/findings.md) nem 124 hiba: sok stílusjelzés, és van téves pozitív (pl. `@Preview` függvény „nem használt”). Tíz eszköztalálat egyedi minősítése a [statikus riportban](Compose_Tetris_Statikus_Elemzes.md) (SA-001…010) található.

### 7.2. Súlyos szabálysértések

| ID | Szabálysértés | Súlyosság | Hatás | Becslés |
|---|---|---|---|---:|
| SV-01 | Csak `drawable-v24` alatt lévő ikonok | Kritikus | Összeomlás API 21-en | 1 h |
| SV-02 | Nem terminálódó ciklus üres alakzatra | Kritikus | Befagyó játék | 1 h |
| SV-03 | Elavult állapot a `LaunchedEffect`-ben | Magas | Nincs gyorsulás | 0,5 h |
| SV-04 | Felszabadított `SoundPool` újrahasználata | Magas | Elnémul | 1,5 h |
| SV-05 | Nem sorosított állapotmódosítás | Magas | Elveszett akciók, elakadás | 4 h |
| SV-06 | Háttérbe lépéskor nem áll le | Magas | Háttérben futó játék | 2 h |
| SV-07 | Játékos szünetének felülírása | Magas | Váratlan folytatás | 1 h |
| SV-08 | Rögzített elrendezés | Magas | Fekvő nézetben játszhatatlan | 10 h |
| SV-09 | Hiányzó akadálymentességi szemantika | Magas | Képernyőolvasóval nem kezelhető | 4 h |
| SV-10 | Elégtelen kontraszt sötét témában | Magas | Rossz olvashatóság | 1 h |
| SV-11 | Túlkomplex `reduce` (35/15) | Magas | Hibaforrás, nehéz módosítás | 6 h |

Összes becsült javítás: kb. 32 óra (regresszió nélkül). Az okok, szabályok és bizonyítékok részletesen: [statikus riport, SV-01…SV-11](Compose_Tetris_Statikus_Elemzes.md). A tételek többségét MI-ügynökös kódáttekintés találta; csak SV-11 eszközjelzés. A Lint az SV-01-et nem jelezte.

### 7.3. JUnit és lefedettség

87 futás (64 logikai egység-, 22 ViewModel-integrációs, 1 infrastruktúra-), mind sikeres; [2026.12.04-i XML-ek](../reports/regression-20261204/), [napló](../reports/environment/gradle-verification-20261204.log). Lefedettség (2026.11.01., Android Studio): játéklogika osztály 87,5 %, metódus 87,1 %, sor 77,4 %, ág 80,6 %; teljes projekt sor 21,9 %. A felület JVM-lefedettsége 0 %, ezt a funkcionális tesztek vizsgálták. [Részletek](Compose_Tetris_Koztes_Riport.md).

## 8. Nem kódalapú vizsgálatok eredményei: funkcionális tesztelés

| Esetek | Terület | PASS | FAIL |
|---|---|---:|---:|
| F-001–003 | Indítás, kezdőállapot | 3 | 0 |
| F-004–008 | Szünet, újraindítás | 5 | 0 |
| F-009–016 | Mozgatás, határok, animáció közbeni bemenet | 8 | 0 |
| F-017–023 | Forgatás, alakzatok | 7 | 0 |
| F-024–028 | Ejtés, automatikus esés | 5 | 0 |
| F-029–035 | Sortörlés, pontozás | 7 | 0 |
| F-036–040 | Szint, sebesség, kijelzés | 4 | 1 (F-039) |
| F-041–044 | Hang, némítás | 4 | 0 |
| F-045–047 | Háttér, visszatérés, újranyitás | 2 | 1 (F-047) |
| F-048–049 | Game over, új játék | 1 | 1 (F-048) |
| F-050 | Óra | 1 | 0 |
| **Összesen** | | **47** | **3** |

Minden eset elvárt és tényleges eredménye, időpontja és bizonyítéka a [jegyzőkönyvben](Compose_Tetris_Funkcionalis_Jegyzokonyv.md) szerepel. A FAIL esetek: az esés nem gyorsul (F-039), újranyitás után nincs hang (F-047), a game over animáció időszakosan elakad (F-048).

**Korlátok:** az előfeltételeket a teszt a belső állapot beállításával hozta létre (szürkedoboz); a hangnál a lejátszás indítását figyeltük, nem a hallhatóságot; F-041–F-044 hangorákuluma helyettesítő (lejátszás-indítás, emberi meghallgatás nélkül); az esetek utolsó futásának gépi eredménye 48 PASS / 2 FAIL, a közölt 47 / 3 az időszakosan elakadó F-048-at hibásnak veszi; F-050-hez az emulátor óráját kézzel állítottuk; emulátor, nem fizikai telefon; egy képernyőméret; az időszakos hibák előfordulási aránya kis mintán mért.

## 9. Projektmenedzsment

### 9.1. Issue-k, mérföldkövek, merge requestek

| Issue | Feladat | Eredménytermék | Tesztterv szerinti keret | Felelős, állapot, elköltött idő |
|---|---|---|---:|---|
| [#1](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/1) | Tesztterv | [dokumentum](Compose_Tetris_Tesztterv.md) | 18 h | **KITÖLTENDŐ (GitLabból)** |
| [#3](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/3) | Környezet és APK | [dokumentum](Compose_Tetris_Kornyezet.md) | 12 h | **KITÖLTENDŐ (GitLabból)** |
| [#4](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/4) | Statikus elemzés | [dokumentum](Compose_Tetris_Statikus_Elemzes.md) | 72 h | **KITÖLTENDŐ (GitLabból)** |
| [#5](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/5) | Funkcionális tervezés | [dokumentum](Compose_Tetris_Funkcionalis_Tesztek.md) | 36 h | **KITÖLTENDŐ (GitLabból)** |
| [#6](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/6) | Funkcionális végrehajtás | [dokumentum](Compose_Tetris_Funkcionalis_Jegyzokonyv.md) | 14 h | **KITÖLTENDŐ (GitLabból)** |
| [#7](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/7) | Kiegészítő JUnit | [dokumentum](Compose_Tetris_Egysegtesztek.md) | 12 h | **KITÖLTENDŐ (GitLabból)** |
| [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8) | Köztes riport | [dokumentum](Compose_Tetris_Koztes_Riport.md) | 36 h | **KITÖLTENDŐ (GitLabból)** |
| [#9](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/9) | Dokumentumreview | [dokumentum](Compose_Tetris_Dokumentumfelulvizsgalat.md) | 4 h | **KITÖLTENDŐ (GitLabból)** |
| **KITÖLTENDŐ** | Végső riport | ez a dokumentum | 18 h | **KITÖLTENDŐ** |
| **KITÖLTENDŐ** | Hibajegyek (BUG-01…11) | [hibajegyzék](Compose_Tetris_Hibajegyek.md) | – | **KITÖLTENDŐ** |

[M2 mérföldkő](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/milestones/2) · [!1](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/1) · [!2 (M2, beolvasztva 2026.11.01.)](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2) · **KITÖLTENDŐ:** M3 mérföldkő és merge request.

### 9.2. Verziókövetési hozzájárulás

A GitLab-repó commitjainak szerzők szerinti száma 2026.11.01-ig (minden ág, merge commitokkal, összesen 26): Szabó Larion 8 (két névírással), cride 8 (**KITÖLTENDŐ: melyik csapattag**), Acsai Gergő 3 (egy `unknown` néven, azonos e-mail-címmel), Juhász Ferenc Márk 2, Komáromi Norbert 2, Kamarás Levente 1, Bartl Bálint 1, kezdő commit 1. A commitszám nem munkaidő és nem a hozzájárulás mértéke.

### 9.3. Megbeszélések és emlékeztetők

A tesztterv heti egy 20–30 perces megbeszélést és emlékeztetőt irányzott elő.

**KITÖLTENDŐ:** a ténylegesen megtartott megbeszélések emlékeztetőinek linkjei (dátum, résztvevők, döntések, feladatok). Ha nem készültek, ezt eltérésként kell itt rögzíteni.

## 10. Eltérések a teszttervtől

| Eltérés | Indoklás / hatás |
|---|---|
| Kézi helyett automatizált funkcionális végrehajtás, MI-segédlettel | Reprodukálható, bizonyítékot ment; emberi megfigyelést (különösen hang, érzet) nem helyettesít |
| Debugger helyett tesztkódból beállított előfeltételek | A specifikált állapotok pontos előállítása |
| Emulátorprofil 480×960 a Pixel 2 (1080×1920) helyett | A rendelkezésre álló AVD; a sűrűségfüggő hibák más eszközön eltérő mértékűek lehetnek |
| API 21 alappróba nem teljes | BUG-01 blokkolja |
| Végrehajtás a tervezett november 2–14. helyett december 4-én | Csúszás; a regressziós idő lerövidült |
| A 124 eszközjelzésből csak 10 kapott egyedi minősítést (SA-001…010) | Időkorlát; a súlyos tételek külön elemzettek |
| Videófelvétel nem készült; F-027/F-028 eltérő kezdőhelyzetből | Állapot-mintavétel és képernyőkép helyettesíti |
| Javítás utáni visszaellenőrzés nem történt | A termékkódot nem javítottuk |
| Lint külön kontrollminta nem készült | Helyette a hamis negatív (SV-01) dokumentálva |

## 11. MI-közreműködés

A dokumentumok MI-segédlettel készültek. A 2026.12.04-i funkcionális futtatót, a futtatást, a kódáttekintést és e riport szövegét Claude Code készítette a csapat kérésére; az eredmények a mellékelt gépi kimenetekből származnak. Részletek: [kiegészítő munkanyag](Compose_Tetris_Kiegeszitesek.md).

## 12. Jóváhagyás

**Jóváhagyó:** KITÖLTENDŐ · **Dátum:** KITÖLTENDŐ
