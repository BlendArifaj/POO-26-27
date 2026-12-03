# POO - Ushtrime per kollokfiumin e pare

## Ushtrimi 1 - Rezervimet per nje koncert

Organizatoret e nje koncerti duan t'i regjistrojne rezervimet dhe te dine sa vende kane mbetur. Cdo rezervim ka nje kod dhe nje numer vendesh.

- Nje rezervim pranohet kur numri i vendeve eshte pozitiv, ka mjaft vende te lira dhe kodi nuk i perket nje rezervimi aktiv.
- Kur anulohet nje rezervim, te gjitha vendet e tij lirohen. Nese kodi nuk gjendet, numri i vendeve te lira mbetet i njejte.
- Pas cdo veprimi, programi tregon rezultatin dhe sa vende jane te lira.

**Shembull me kapacitet prej 5 vendesh**

| Veprimi | Rezultati | Vende te lira |
| --- | --- | ---: |
| Rezervo 3 vende me kodin A12 | Pranohet | 2 |
| Rezervo 1 vend me kodin A12 | Refuzohet, sepse kodi tashme perdoret | 2 |
| Rezervo 3 vende me kodin B10 | Refuzohet, sepse nuk ka mjaft vende | 2 |
| Anulo rezervimin A12 | Anulohet | 5 |
| Rezervo 3 vende me kodin B10 | Pranohet | 2 |

## Ushtrimi 2 - Gjeje numrin

Ne fillim te cdo loje, programi zgjedh rastesisht nje numer te plote nga 1 deri ne 20, duke i perfshire te dy kufijte. Lojtari e shkruan hamendesimin ne konsolle dhe ka deri ne tri tentativa te vlefshme.

Kur lojtari gabon, programi i tregon nese numri i fshehur eshte me i madh apo me i vogel se numri qe dha. Nje numer jashte intervalit refuzohet dhe nuk numeron si tentative. Loja perfundon menjehere kur lojtari e gjen numrin. Nese mbarojne tentativat, programi e zbulon numrin.

**Shembull kur numri i fshehur eshte 14**

| Hyrja e lojtarit | Pergjigjja e programit | Tentativa te mbetura |
| --- | --- | ---: |
| 25 | Jep nje numer nga 1 deri ne 20 | 3 |
| 9 | Numri i fshehur eshte me i madh | 2 |
| 16 | Numri i fshehur eshte me i vogel | 1 |
| 14 | E gjete ne tentativen e trete | 0 |

## Ushtrimi 3 - Biletat e transportit

Nje sportel duhet te pergatise nje fature per nje grup udhetaresh. Cdo udhetar zgjedh llojin e biletes dhe numrin e zonave qe do t'i kaloje, nga 1 deri ne 4. Ne fature duhet te shfaqen lloji dhe cmimi i seciles bilete, si dhe totali i grupit.

| Lloji i biletes | Tarifa |
| --- | --- |
| E rregullt | 1 euro per zone |
| Studentore | 0.50 euro per zone |
| Ditore | 3 euro, pavaresisht nga numri i zonave |

**Shembull**

| Bileta | Zona | Cmimi |
| --- | ---: | ---: |
| E rregullt | 2 | 2.00 euro |
| Studentore | 3 | 1.50 euro |
| Ditore | 4 | 3.00 euro |
| **Gjithsej** | | **6.50 euro** |

Sporteli planifikon te ofroje edhe bileta me tarifa te tjera. Kur te shtohet nje lloj i ri bilete, pjesa qe pergatit faturen duhet te vazhdoje te punoje pa ndryshime.

## Ushtrimi 4 - Porosite ne nje kafene

Nje kafene do nje program ne Java qe mban porosine e klientit dhe pergatit faturen. Porosia fillon e zbrazet. 
Kamarieri mund te shtoje artikuj dhe te heqe nje artikull nga porosia. Dy artikuj me te njejtin emer mund te jene ne te njejten porosi. 
Kur hiqet nje prej tyre, tjetri mbetet ne fature.

Kafeneja shet keto artikuj.

| Artikulli | Rregulli i cmimit |
| --- | --- |
| Pije e zakonshme | Cmimi i shenuar ne menu |
| Pije me shtesa | Cmimi i pijes plus 0.50 euro per secilen shtese |
| Meny fikse | Sanduiç dhe pije per 4.00 euro gjithsej. Ne fature shfaqet si nje artikull. |

Fatura i shfaq artikujt sipas rendit ne te cilin jane shtuar, me emrin dhe cmimin e secilit. Pas listes shfaqet totali. Kur porosia eshte bosh, totali eshte 0.00 euro. Nese kamarieri tenton te heqe nje artikull qe nuk gjendet ne porosi, programi e njofton dhe e ruan porosine siç ishte.

**Skenari qe duhet te funksionoje**

1. Shto nje çaj qe kushton 1.00 euro.
2. Shto nje kafe me dy shtesa. Kafeja ne menu kushton 1.50 euro.
3. Shto nje meny fikse.
4. Shfaq faturen. Totali i pritur eshte **7.50 euro**.
5. Hiqe çajin dhe shfaq faturen perseri. Totali i pritur eshte **6.50 euro**.

Paraqit edhe nje rast me dy artikuj me te njejtin emer dhe demonstro se mund te hiqet vetem njeri. Ne fund, shpjego shkurt si do ta pershtatje zgjidhjen nese kafeneja shton nje artikull me nje rregull tjeter cmimi.
