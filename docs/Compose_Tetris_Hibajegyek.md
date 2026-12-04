# Compose Tetris – Hibajegyzék

**Azonosító:** ALPHA-TETRIS-BUG-001 · **Verzió:** 1.2 · **Dátum:** 2026.12.04.

**Tesztelt verzió:** upstream `234416c455cd0b5524b7f2a7e91aaa9f6206457a`, debug APK SHA-256 `9035f72ab68d2f3ee5300ca36898fdc810494a42087fa60f52b463666254faf5`.
**Bejelentő:** ALPHA csapat (automatizált futás és kódáttekintés MI-segédlettel). **Környezet:** Android Emulator, API 35 (ahol nincs más jelölve), 480×960.
**Státusz mind:** Nyitott; a termékkódot nem javítottuk. GitLab: [#12–#22](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues?label_name%5B%5D=bug).

| ID | Cím | Súlyosság | Prioritás | Felfedte |
|---|---|---|---|---|
| [BUG-01](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/12) | Android 5.0-n az app indításkor összeomlik | Kritikus | P1 | API 21 F-001 |
| [BUG-02](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/13) | Korai ejtés végtelen ciklust indít, ismételve a játék befagy | Kritikus | P1 | F-051, F-052 |
| [BUG-03](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/14) | Az esés nem gyorsul a szinttel | Magas | P1 | F-039 |
| [BUG-04](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/15) | Activity-újralétrehozás után nincs hang | Magas | P1 | F-047, F-054 |
| [BUG-05](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/16) | Párhuzamos állapotfrissítés: elveszett akciók, beragadt animációs állapot | Magas | P1 | F-048, F-055, F-057 |
| [BUG-06](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/17) | Sortörlés alatt háttérbe küldött játék tovább fut | Magas | P2 | F-056 |
| [BUG-07](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/18) | A játékos szünetét a visszatérés feloldja | Magas | P2 | F-053 |
| [BUG-08](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/19) | Fekvő nézetben a játékgombok nem elérhetők | Magas | P2 | F-054 |
| [BUG-09](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/20) | A vezérlők képernyőolvasóval nem használhatók rendesen | Magas | P2 | akadálymentességi fa |
| [BUG-10](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/21) | Sötét rendszertémában olvashatatlanul halvány feliratok | Magas | P2 | megjelenési próba |
| [BUG-11](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/22) | A Next előnézet kilóg a kijelzőből, nagy betűnél az órára lóg | Közepes | P3 | képernyőképek |

## BUG-01 – Android 5.0-n az app indításkor összeomlik

**GitLab:** [#12](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/12)

- **Reprodukció:** API 21 emulátoron telepítés, indítás. 
- **Várt:** a kezdőképernyő megjelenik (a projekt minimuma `minSdk 21`, README).
- **Tényleges:** „Unfortunately, Tetris has stopped”; `Resources$NotFoundException` a `GameScoreboard` (`GameScreen.kt:168`) vektorbetöltésénél.
- **Ok:** `ic_baseline_music_off_24.xml` és `ic_baseline_pause_24.xml` csak a `res/drawable-v24` mappában van.
- **Bizonyíték:** [Logcat](../reports/functional/api21/F-001.logcat.txt); ismételt indítás: [Logcat](../reports/functional/api21/F-001_launch-crash.logcat.txt), [kép a hibaablakról](../reports/functional/api21/F-001_launch.png).
- **Javaslat:** a két XML áthelyezése `res/drawable` alá.

## BUG-02 – Korai ejtés végtelen ciklust indít

**GitLab:** [#13](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/13)

- **Reprodukció:** Start; az első alakzat megjelenése előtt nyomd meg a ▲ (ejtés) gombot; ismételd új játékkal többször.
- **Várt:** a bemenet hatástalan, a játék fut.
- **Tényleges:** egy háttérszál folyamatosan egy processzormagot terhel; 4 magos emulátoron a 4. korai ejtés után a játék nem lép többet.
- **Ok:** `GameViewModel.kt` Drop ága: üres alakzatra az érvényesség mindig igaz, a `while` ciklus sosem lép ki.
- **Bizonyíték:** [F-051](../reports/functional/api35/F-051.txt), [F-052](../reports/functional/api35/F-052.txt).
- **Javaslat:** `if (state.spirit == Empty) return@run state`.

## BUG-03 – Az esés nem gyorsul a szinttel

**GitLab:** [#14](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/14)

- **Reprodukció:** hasonlítsd össze az automatikus esés ütemét 0, 20 és 200 törölt sornál.
- **Várt:** gyorsulás (README: „The drop speed of the box increases with the number of rows eliminated”); kb. 650 / 595 / 155 ms.
- **Tényleges:** medián 650 / 667 / 652 ms.
- **Ok:** `MainActivity.kt:38–42`: a `LaunchedEffect(Unit)` az első kompozíció `viewState` példányát olvassa.
- **Bizonyíték:** [F-039](../reports/functional/api35/F-039.txt).
- **Javaslat:** a cikluson belül `viewModel.viewState.value.level` olvasása.

## BUG-04 – Activity-újralétrehozás után nincs hang

**GitLab:** [#15](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/15)

- **Reprodukció:** hanggal játék; Back (vagy elforgatás); visszanyitás ugyanabban a folyamatban; mozgatás.
- **Várt:** a hangok szólnak.
- **Tényleges:** egyetlen hanglejátszás sem indul.
- **Ok:** `logic/Utils.kt`: a `SoundPool` `by lazy` singleton; `release()` után ugyanazt a felszabadított példányt használja.
- **Bizonyíték:** [F-047](../reports/functional/api35/F-047.txt), [F-054](../reports/functional/api35/F-054.txt).
- **Javaslat:** `init()` hozzon létre új `SoundPool`-t, `release()` nullázza.

## BUG-05 – Párhuzamos állapotfrissítés

**GitLab:** [#16](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/16)

- **Reprodukció (időszakos):** (a) töltsd tele a pályát game overig – néha a törlőanimáció végén a játék ottmarad; (b) sortörlés közben tartsd nyomva a ◀ gombot sok ismétlésben.
- **Várt:** GameOver, illetve futó játék.
- **Tényleges:** a játék ScreenClearing (F-048: 13-ból 2; F-049 előfeltétele: 8-ból 1) vagy LineClearing (F-055: egy sorozat 22. köre) állapotban ragad. Közvetlen dupla `dispatch` esetén 200-ból 199-szer elveszik az egyik hatás (F-057).
- **Valószínű ok:** `GameViewModel.dispatch/reduce`: minden akció a hívás pillanatának állapot-másolatából indul, `Dispatchers.Default`-on fut és feltétel nélkül felülír; a figyelmen kívül hagyott akció is visszaírja a régi állapotot. Az F-057 a mechanizmust közvetlenül mutatja; az elakadásoknál az oksági kapcsolat kódelemzésből következtetett.
- **Bizonyíték:** [F-048 hibás futás](../reports/functional/api35/reruns/F-048_run4.txt), [F-049 elakadás](../reports/functional/api35/reruns/F-049_gameover-hang.txt), [ismétlések](../reports/functional/api35/reruns/), [F-055](../reports/functional/api35/F-055.txt), [F-057](../reports/functional/api35/F-057.txt).
- **Javaslat:** akciók soros feldolgozása egy fogyasztóval, mindig az aktuális állapotból.

## BUG-06 – Sortörlés alatt háttérbe küldött játék tovább fut

**GitLab:** [#17](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/17)

- **Reprodukció:** teljes sor lerakása; a villogás alatt Home; várj 5 s-ot; térj vissza.
- **Várt:** szünet a háttérben. **Tényleges:** Running, az alakzatok tovább esnek.
- **Ok:** a `Pause` csak `Running` állapotban hat; az animáció végén feltétel nélkül `Running` lesz.
- **Bizonyíték:** [F-056](../reports/functional/api35/F-056.txt).

## BUG-07 – A játékos szünetét a visszatérés feloldja

**GitLab:** [#18](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/18)

- **Reprodukció:** Pause; Home; vissza az appba.
- **Várt:** szünetben marad (javasolt, a csapat által még elfogadandó elvárás: a játékos szándéka megmarad; a README erről nem rendelkezik). **Tényleges:** azonnal folytatódik.
- **Ok:** `MainActivity.kt` `onResume` mindig `Action.Resume`-ot küld.
- **Bizonyíték:** [F-053](../reports/functional/api35/F-053.txt), [kép](../reports/functional/api35/F-053_1_back.png).

## BUG-08 – Fekvő nézetben a játékgombok nem elérhetők

**GitLab:** [#19](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/19)

- **Reprodukció:** futó játékban forgasd el az eszközt.
- **Várt:** használható elrendezés vagy álló nézetre zárás. **Tényleges:** az irány- és forgatógombok a képernyőn kívül vannak.
- **Ok:** rögzített dp-magasságú, nem görgethető `Column` (`GameBody.kt`), a manifest nem korlátozza a tájolást.
- **Bizonyíték:** [kép](../reports/functional/api35/F-054_1_landscape.png).

## BUG-09 – Képernyőolvasós használat

**GitLab:** [#20](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/20)

- **Reprodukció:** `uiautomator dump` / TalkBack.
- **Várt:** minden vezérlő megnevezett és aktiválható. **Tényleges:** a ◀ ▼ ▶ gombokhoz nincs kattintható elem; a Sounds/Pause/Reset kattintható elemeknek nincs neve.
- **Ok:** `GameButton.kt` `pointerInteropFilter` szemantika nélkül; üres tartalom, `contentDescription` nélkül.
- **Bizonyíték:** [akadálymentességi fa](../reports/functional/accessibility-uiautomator-api35.xml). TalkBackkel kézi próba nem történt.

## BUG-10 – Sötét témában halvány feliratok

**GitLab:** [#21](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/21)

- **Reprodukció:** rendszer sötét téma, app indítása.
- **Várt:** olvasható feliratok. **Tényleges:** a Score/Lines/Level/Next és TETRIS fehér, világos háttéren (számolt kontraszt kb. 2,4:1 és 1,6:1).
- **Ok:** a `Text` elemek nem adnak meg színt, a rögzített világos háttér nem követi a témát.
- **Bizonyíték:** [kép](../reports/functional/appearance-dark/F-058_1_appearance.png).

## BUG-11 – A Next előnézet kilóg

**GitLab:** [#22](https://git-okt.sed.inf.szte.hu/softwaretesting2026/in1091la8/alpha/-/issues/22)

- **Reprodukció:** indítás 480×960 / 160 dpi eszközön; vagy 1,3× betűméret.
- **Várt:** az előnézet a kijelzőn belül. **Tényleges:** jobbra túllóg a kereten; nagy betűnél az órát takarja.
- **Ok:** `GameScreen.kt`: rögzített 35 px kockaméret, magasság nélküli `Canvas`.
- **Bizonyíték:** [kép](../reports/functional/api35/F-040_1_level10.png), [1,3×](../reports/functional/appearance-font130/F-058_1_appearance.png). Más sűrűségű eszközön nem ellenőriztük.
