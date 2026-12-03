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