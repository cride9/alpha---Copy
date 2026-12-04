# Compose Tetris – Technikai dokumentumellenőrzési jegyzőkönyv

**Azonosító:** ALPHA-TETRIS-REV-002 · **Verzió:** 1.5 · **Dátum:** 2026.12.04.
**Hatókör:** M2 köztes riport és a hozzá kapcsolódó mérési dokumentumok.
**Módszer:** MI-segédlettel végzett szerkesztői és gépi következetesség-ellenőrzés.
**Kapcsolódó feladat:** [#9 – Dokumentumreview](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/9).

*Az alábbi táblázat M2-állapot; a hivatkozott jegyzőkönyv fájl 2026.12.04. óta az M3 eredményeket tartalmazza.*

## Elvégzett ellenőrzések

| Ellenőrzési terület | Megállapítás | Bizonyíték |
|---|---|---|
| Verzióazonosítás | A vizsgált upstream SHA rögzített; a tesztelt másolat 42 main fájlja egyezik. | [Forrásmanifest](../reports/environment/source-manifest.json) |
| JUnit-eredmények | Kilenc suite, 87 testcase; 87 PASS, 0 failure/error/skipped. Az esetszintű melléklet az XML-ekből készült. | [87 eredmény](../reports/unit/test-cases.md), [XML-ek](../reports/unit/xml/) |
| Buildbizonyíték | November 1-jei újrafuttatás; 40 végrehajtott feladat, sikeres build. | [Napló](../reports/environment/gradle-verification-20261101.log) |
| Statikus darabszámok | 23 Lint- és 101 Detekt-jelzés; a tíz értékelt találat elkülönül a végső súlyoshibacél mennyiségétől. | [Találatlista](../reports/static/findings.md), [statikus riport](Compose_Tetris_Statikus_Elemzes.md) |
| Telefonos állapot | Nincs Androidos telefon; a telefonos tesztek M3-ban következnek. Nem szerepelnek végrehajtottként. | [Köztes állapotjelentés](Compose_Tetris_Funkcionalis_Jegyzokonyv.md) |
| Riport szerkezete | Azonosító, verzió, összefoglaló, feladatok, eredmények, erőforrások, terv/tény és eltérések szerepelnek. | [Köztes riport](Compose_Tetris_Koztes_Riport.md) |
| Projektkövetés | #8 és !2 hivatkozása szerepel a riportban; #8 leírásában megtalálható a fájllink. | [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8), [!2](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2) |
| Ütemezés | A belső M3-célok és a menetrendi határidők külön szerepelnek. | [Tesztterv](Compose_Tetris_Tesztterv.md), [követelménykövetés](Compose_Tetris_Kovetelmenyek.md) |
| Hivatkozások és adatformátum | A repón belüli dokumentum- és eredményhivatkozások, az XML/JSON darabszámok ellenőrizve. | A kapcsolódó fájlok és a gépi összesítő. |

## Hivatalos formai követelmények ellenőrzése

Forrás: [köztesriport-kiírás](https://okt.inf.szte.hu/tesztalap/gyakorlat/gyakp3/) és [oktatói minta](https://okt.inf.szte.hu/tesztalap/gyakorlat/Intermediate_report/). Ellenőrzött dokumentum: **ALPHA-TETRIS-KR-002, 1.3 változat**.

| Ellenőrzés | Eredmény |
|---|---|
| Azonosító, cím, dátum | Szerepelnek a címben és a dokumentumadatokban. |
| Verziókövetés | 1.3 verzió, változástörténet, alapcommit és GitLab-fájltörténet szerepel. |
| Tagolás | A szoftver, csapattagok és verziótörténet külön alfejezet; a beszámoló nyolc főfejezetre tagolódik. |
| Dokumentált issue és fájllink | A [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8) létezik; a riport és az issue kölcsönösen hivatkoznak egymásra. |
| Becsült ráfordítás az issue-ban | A felületen 4d 4h, azaz 36h estimate és `estimate:36h` címke látható. |
| Leadási formátum | A dokumentum Markdown-fájl a csapat GitLab-repójában. |

## Az ellenőrzés során rendezett észrevételek

| Azonosító | Észrevétel | Elvégzett rendezés |
|---|---|---|
| REV-001 | A funkcionális lap ismétlődő, üres futási sorokat tartalmazott, miközben nem történt telefonos futás. | M2 állapotjelentés készült; a telefonhiány, az 50 specifikált eset és az M3 végrehajtási terv egyértelmű. |
| REV-002 | A korábbi szöveg az M3 munkáit a köztes dokumentum hiányosságaként kezelte. | Az eredmények és a következő szakasz feladatai külön fejezetbe kerültek, az átütemezés indoklásával. |
| REV-003 | Több dokumentum eltérő állapot- és verziószöveget használt. | A köztes riport, tesztterv, specifikáció, környezeti riport és követelménykövetés összehangolva. |
| REV-004 | Több dokumentumban is hibásan szerepelt az android telefon hiánya, a [devices.txt](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/blob/feature/koztesriport/reports/environment/devices.txt?ref_type=heads) üresen hagyása miatt.| Hibák átírása, issue létrehozása a [devices.txt](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/blob/feature/koztesriport/reports/environment/devices.txt?ref_type=heads) kitöltéssére. |

## Következtetés és a következő review

Az M2 dokumentumcsomag a lefutott méréseket, a telefonos eszközhiányt és az M3 feladatait következetesen rögzíti. Ez technikai dokumentumellenőrzés; személyes csapattársi vagy oktatói jóváhagyást nem helyettesít. A szerzőn kívüli csapattársi review a november 16-i témához kapcsolódó következő szakasz feladata; tervezett kerete 4 személyóra. A review során a tényleges ellenőrző, dátum, verzió és döntés a #9 feladatban kerül rögzítésre.

## M3 dokumentumellenőrzés (2026.12.04.)

MI-segédlettel végzett belső következetesség-ellenőrzés a végső riportra, a jegyzőkönyvre, a hibajegyzékre és a statikus riportra: számok egyeztetése a gépi kimenetekkel, PASS verdiktek szúrópróbája a képernyőképekkel, hivatkozások ellenőrzése. Ez nem helyettesíti a csapattársi felülvizsgálatot (#9), amely nincs rögzítve.

Eredmény: a talált hiányosságok alapján 8 funkcionális esetet szigorítottunk és újrafuttattunk, az API 21 hibaablakról új kép készült, a futásszámok, commit-számok és elavult M2-szövegek javítva.
