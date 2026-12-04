# Compose Tetris – Követelménykövetés az M2 beszámolóhoz

**Azonosító:** ALPHA-TETRIS-REQ-002 · **Verzió:** 1.5 · **Dátum:** 2026.12.04.

## Formai előírások – 7 pont

Az alábbi megfeleltetés a [riportkiírás](https://okt.inf.szte.hu/tesztalap/gyakorlat/gyakp3/) és az [oktatói minta](https://okt.inf.szte.hu/tesztalap/gyakorlat/Intermediate_report/) alapján készült. Fődokumentum: [Köztes riport 1.5](Compose_Tetris_Koztes_Riport.md).

| Formai követelmény | Pont | Megvalósítás |
|---|---:|---|
| Dokumentumazonosító, cím, dátum | 1 | A riport címe és 1. fejezete. |
| Verziókövetési adatok | 1 | 1.3. alfejezet, mérési alapcommit, fájltörténet, !2 MR. |
| Strukturált dokumentum | 1 | Nyolc számozott fejezet; a minta szerinti külön szoftver-, csapattag- és verziótörténeti alfejezet. |
| Dokumentált GitLab-issue | 2 | [#8](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/8), a riport hivatkozásával. |
| Becsült ráfordítás az issue-ban | 2 | #8: 36h estimate és `estimate:36h` címke. |

A leadási formátum **Markdown (`.md`)**, a [kurzuskövetelmények](https://okt.inf.szte.hu/tesztalap/gyakorlat/kovetelmenyek/) szerint. A fájl a csapat GitLab-repójában érhető el; a #8 issue-ból közvetlenül megnyitható. Az issue estimate értéke 36h (a felületen 4d 4h), címkéje `estimate:36h`; a november 1-jei ellenőrzéskor mindkettő szerepelt.

## Tartalmi elemek – 8 pont

| Tartalmi követelmény | Pont | Megvalósítás |
|---|---:|---|
| Vezetői összefoglaló | 1 | 2. fejezet. |
| Elvégzett feladatok | 2 | 3. fejezet, feladat- és termékhivatkozások. |
| Elért eredmények | 2 | 4. fejezet, JUnit/Lint/Detekt és a telefonos tesztek köztes állapota. |
| Tényleges idő és egyéb erőforrások | 1 | 5. fejezet: GitLabban rögzített 17h 12m, eszközök és szoftververziók. |
| Előrehaladás a teszttervhez képest | 1 | 6. fejezet, terv/tény összesítés. |
| Eddigi és várható eltérések, indoklás | 1 | 7. fejezet, átütemezés, ráfordítás és dokumentálási időpont. |

A mintában bemutatott lefedettségi adatok másik projekt példái. A Compose Tetris választott kódalapú feladata statikus elemzés; a riport a saját méréseket tartalmazza, és a 2026.11.01-i lefedettségmérést a [köztes riport 4.5. fejezete](Compose_Tetris_Koztes_Riport.md) tartalmazza.

## M2 eredményei és M3 feladatai

| Terület | M2 köztes eredmény | M3 folytatás |
|---|---|---|
| Build és forrásazonosítás | Sikeres debug build, 42/42 egyező main fájl. | Eszközre telepítés és futtatási adatok. |
| JUnit | 87/87 sikeres futás, esetszintű eredmények. | Regressziós újrafuttatás a változások után. |
| Statikus elemzés | Lint 23/0, Detekt 101; tíz részletes értékelés, öt kézi hibajelölt. | Találatok további minősítése és a végső statikus feladat lezárása. |
| Funkcionális tesztek | 50 részletes specifikáció. Telefonos futás még nem történt. | Első 25 prioritásos eset, majd a teljes 50-es katalógus és API 21 alappróba. |
| Dokumentáció | M2 riport, környezeti és tesztriportok, technikai ellenőrzési jegyzőkönyv. | November 16-i dokumentumreviewhoz kapcsolódó csapattársi ellenőrzés; végső összesítés. |

A tíz súlyos statikus szabálysértés és az 50 végrehajtott funkcionális eset a [végső riport követelménye](https://okt.inf.szte.hu/tesztalap/gyakorlat/gyakp3/). Az M2 ezek aktuális előrehaladását mutatja be; az első 25 eszközös futás korábbi belső céldátumának módosítását a riport külön indokolja.

## Féléves menetrend

| Esemény | Időpont, Europe/Budapest |
|---|---|
| M2 menetrendi feltöltés | 2026.11.01. 08:00 |
| Köztes bemutató, hétfői csoport | 2026.11.02. |
| Dokumentumreview témájú gyakorlat | 2026.11.16. hete |
| Statikus kódanalízis témájú gyakorlat | 2026.11.23. hete |
| M3 végső feltöltés | 2026.12.06. 08:00 |

Forrás: [féléves menetrend](https://okt.inf.szte.hu/tesztalap/menetrend/). Csoportos eltérés esetén a CooSpace-közlés az irányadó. A riport véglegesítésének tényleges időpontját a verziótörténet és a GitLab-commitok őrzik; az időbeli eltérést a köztes riport 7. fejezete tartalmazza.

## M3 végső riport – követelmények megfeleltetése (2026.12.04.)

| Követelmény | Pont | Megvalósítás ([végső riport](Compose_Tetris_Vegso_Riport.md)) | Állapot |
|---|---:|---|---|
| Azonosító, cím, dátum | 1 | 1. fejezet | Kész |
| Verziókövetési adatok | 1 | 1. és 1.2. fejezet | Kész |
| Strukturált dokumentum | 1 | 12 fejezet | Kész |
| Dokumentált GitLab-issue | 2 | 1. fejezet | **Csapat: issue felvétele** |
| Becsült ráfordítás az issue-ban | 2 | 1. fejezet | **Csapat** |
| Vezetői összefoglaló | 2 | 2. | Kész |
| Tesztelési feladat | 1 | 3. | Kész |
| Projekttermékek | 1 | 4. | Kész |
| Elért eredmények | 2 | 5. | Kész |
| Tényleges idő és erőforrások | 2 | 6. | **Csapat: tényleges órák** |
| Kódalapú eredmények (10 súlyos szabálysértés) | 5 | 7. | Kész (11 + lefedettség) |
| Nem kódalapú eredmények (50 funkcionális teszt) | 5 | 8. | Kész |
| Projektmenedzsment: issue-k és emlékeztetők | 5 | 9. | **Csapat: M3 issue-k és emlékeztetők** |
