# ALPHA – Compose Tetris tesztelési dokumentáció

Szoftvertesztelés gyakorlat, IN1091LA8, 2026/2027. I. félév. A választott projektfeladat **statikus kódelemzés és funkcionális tesztelés**; a JUnit-csomag kiegészítő vizsgálat.

Az alkalmazás forrása a [GitHub-projektben](https://github.com/vitaviva/compose-tetris/tree/234416c455cd0b5524b7f2a7e91aaa9f6206457a) marad. Ez a GitLab-repó az órára szükséges Markdown-dokumentumokat és mérési eredményeket tartalmazza.

## Végső eredmények – 2026.12.04.

**[Végső riport](docs/Compose_Tetris_Vegso_Riport.md)**

| Vizsgálat | Eredmény | Bizonyíték |
|---|---|---|
| Funkcionális tesztek (API 35 emulátor, automatizált) | 50 végrehajtva: 47 PASS, 3 FAIL | [Jegyzőkönyv](docs/Compose_Tetris_Funkcionalis_Jegyzokonyv.md), [gépi eredmények](reports/functional/api35/results.json) |
| API 21 | Az app indításkor összeomlik | [Logcat](reports/functional/api21/F-001.logcat.txt) |
| Súlyos szabálysértések | 11 elemezve | [Statikus riport](docs/Compose_Tetris_Statikus_Elemzes.md) |
| Hibák | 11 | [Hibajegyzék](docs/Compose_Tetris_Hibajegyek.md) |
| JUnit | 87/87 PASS | [Napló](reports/environment/gradle-verification-20261204.log) |
| Lint / Detekt (11.01.) | 23 warning, 0 error / 101 jelzés | [Találatlista](reports/static/findings.md) |

A 47/3 értékelés az időszakosan elakadó F-048-at hibásnak veszi; az esetek utolsó futásának gépi eredménye 48 PASS / 2 FAIL. A hangesetek emberi meghallgatás nélkül, lejátszás-indítás alapján PASS-ok.

## Dokumentumok

- [Végső riport](docs/Compose_Tetris_Vegso_Riport.md)
- [Megbeszélés-emlékeztetők](docs/Compose_Tetris_Megbeszelesek.md)
- [Köztes riport](docs/Compose_Tetris_Koztes_Riport.md)
- [Tesztterv](docs/Compose_Tetris_Tesztterv.md) és [követelménykövetés](docs/Compose_Tetris_Kovetelmenyek.md)
- [Funkcionális specifikáció](docs/Compose_Tetris_Funkcionalis_Tesztek.md), [végrehajtási jegyzőkönyv](docs/Compose_Tetris_Funkcionalis_Jegyzokonyv.md), [hibajegyzék](docs/Compose_Tetris_Hibajegyek.md)
- [Statikus elemzés](docs/Compose_Tetris_Statikus_Elemzes.md) és [egység-/integrációs tesztek](docs/Compose_Tetris_Egysegtesztek.md)
- [Környezeti riport](docs/Compose_Tetris_Kornyezet.md)
- [Dokumentumfelülvizsgálat](docs/Compose_Tetris_Dokumentumfelulvizsgalat.md) és [MI-közreműködés](docs/Compose_Tetris_Kiegeszitesek.md)

## Menetrend

A [féléves menetrend](https://okt.inf.szte.hu/tesztalap/menetrend/) szerint, hétfői csoport és budapesti helyi idő alapján: köztes riport **november 1. 08:00**, bemutató **november 2.**, végső leadás **december 6. 08:00**. Csoportos eltérés esetén a CooSpace-közlés az irányadó. A köztes szakaszt a beolvasztott [!2 merge request](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/merge_requests/2) zárta; a végső eredmények a [végső riportban](docs/Compose_Tetris_Vegso_Riport.md) vannak.
