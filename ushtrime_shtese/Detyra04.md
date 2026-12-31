# Detyra - Menaxhimi i notave te studenteve

Te krijohet nje program ne Java qe lexon dhe perpunon te dhenat e studenteve nga file `students.txt`.

Cdo rresht perfaqeson nje student dhe notat e tij. Secili student ka te pakten nje lende, por numri i lendeve mund te jete i ndryshem.

## Formati i file

```text
{id}-{student_name};{subject}-{grade};{subject}-{grade};...
```

Shembull i permbajtjes se file:

```text
101-Arta Krasniqi;POO-9;Matematike-8;KNK-10
102-Erion Gashi;POO-6;Matematike-5
103-Sara Berisha;POO-10;KNK-9;Databaza-8;Matematike-10
104-Lis Ahmeti;POO-7
```

## Kerkesat

- Te lexohen te dhenat me `Scanner` dhe te krijohet nje objekt per secilin student, se bashku me lendet dhe notat e tij.
- Te mundesohet kerkimi i studentit sipas ID-se dhe llogaritja e mesatares se notave.
- Te gjendet studenti me mesataren me te larte.
- Te mundesohet shtimi i nje studenti dhe shtimi ose ndryshimi i notes se nje lende per nje student ekzistues.
- Te validohet qe nota eshte numer i plote nga 5 deri ne 10 dhe qe nje student nuk ka dy nota per te njejten lende.
- Te trajtohen rreshtat me format te pavlefshem ose ID te perseritura. Nese nje rresht eshte i pavlefshem, te paraqitet gabimi dhe te vazhdohet leximi i rreshtave te tjere.
- Pas ndryshimeve, te ruhen te gjitha te dhenat ne te njejtin format me `FileWriter`, pa krijuar duplikate.

Emrat e studenteve dhe lendeve nuk duhet te permbajne karakteret ndarese `-` dhe `;`.

Testoni funksionalitetet ne `main()`. Pas ruajtjes, lexoni perseri file per te verifikuar ndryshimet. Nuk kerkohet menu ose GUI.

**Bonus:** Te krijohet nje file tjeter me ID-ne, emrin dhe mesataren e secilit student, te renditur sipas mesatares nga me e larta.
