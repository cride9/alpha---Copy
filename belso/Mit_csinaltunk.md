# Mit csináltunk? – csapaton belüli összefoglaló (NEM a GitLabra való)

## Egy mondatban
A nyílt forráskódú Compose Tetris Android-játékot teszteltük: statikus elemzés, 87 JUnit-teszt, 50 funkcionális teszt emulátoron, és a talált hibák dokumentálása.

## Mérföldkövek
1. **M1 – Tesztterv:** mit tesztelünk, hogyan, ki, mikor.
2. **M2 – Köztes riport:** környezet felépítése, Lint (23 figyelmeztetés) és Detekt (101 jelzés), 50 funkcionális teszteset megírása, 87 JUnit-teszt, lefedettség (logika: 77,4 % sor).
3. **M3 – Végső riport:** az 50 eset lefuttatása, 11 súlyos szabálysértés elemzése, 11 hiba.

## Hogyan futottak a funkcionális tesztek
Nem kézzel nyomkodtuk. Instrumentált tesztkód indította az appot Android emulátoron, valódi érintéseket küldött, és ellenőrizte a belső állapotot, képernyőképet és logot mentve. A kezdőhelyzeteket (pl. majdnem teli sor) a teszt a belső állapot beállításával hozta létre (szürkedoboz). A kódot, a futtatást és a doksik szövegét MI (Claude Code, korábban ChatGPT) készítette. **Ezt mondjuk meg nyíltan**, benne van a riportban is.

## Eredmény
47 PASS, 3 FAIL az 50-ből (a 3. hiba, F-048, csak néha jön elő: 13-ból 2); 7 célzott hibapróba mind hibát mutatott; Android 5.0-n az app el sem indul.

## A legfontosabb hibák egyszerűen
- **Android 5.0 összeomlás:** két ikon csak az API 24+ mappában van, régebbi telefon nem találja.
- **Befagyás:** ha az első elem megjelenése előtt ejtünk, üres alakzaton végtelen ciklus indul.
- **Nincs gyorsulás:** az időzítő ciklus mindig az induláskori szintet olvassa.
- **Nincs hang újranyitás után:** a hanglejátszót felszabadítja, de nem hoz létre újat.
- **Versenyhelyzet:** több akció párhuzamosan írja felül az állapotot; elveszik bemenet, néha beragad a game over.
- **Életciklus:** sortörlés közben háttérbe téve tovább fut; a saját szünetünket visszatéréskor feloldja.
- **Felület:** fekvő nézetben eltűnnek a gombok, képernyőolvasóval nem kezelhető, sötét témában halvány.

## Várható kérdések
- **Miért ment át a 87 JUnit, ha ennyi a hiba?** A JVM-teszt a logikát nézi; az erőforrás, életciklus, elrendezés és időzítés csak eszközön látszik.
- **Mi a statikus és a funkcionális tesztelés különbsége?** Az egyik futtatás nélkül a kódot nézi, a másik a futó program viselkedését a követelményekhez képest.
- **Milyen technikákat használtunk?** Ekvivalenciaosztályok, határértékek (pl. pálya széle, 9/10 sor a szintváltásnál), állapotátmenet (szünet, game over), tapasztalatalapú próbák.
- **Mi a lefedettség korlátja?** Megmutatja, mi futott le, azt nem, hogy helyes-e.
- **Javítottátok a hibákat?** Nem, a feladat tesztelés volt; javaslat és becslés van.
- **Telefonon próbáltátok?** Nem, emulátoron.
