# Detyra - Sistemi i menaxhimit te bibliotekes

Te krijohet nje program ne Java per menaxhimin e librave dhe revistave ne nje biblioteke. Cdo material ka nje ID unike, titull, vit te publikimit dhe status te huazimit. Ne fillim, materialet jane te lira. Librat kane edhe autorin, ndersa revistat kane numrin e edicionit.

Programi duhet te mundesoje regjistrimin, kerkimin sipas ID-se, huazimin dhe kthimin e materialeve, si dhe paraqitjen e materialeve te lira.

## Rregullat e huazimit

- Librat mund te huazohen per 14 dite. Denimi eshte 0.50 euro per cdo dite vonese.
- Revistat mund te huazohen per 7 dite. Denimi eshte 0.30 euro per cdo dite vonese.
- Gjate kthimit jepet numri total i diteve te huazimit dhe llogaritet denimi. Brenda afatit nuk ka denim.

## Kerkesat

- Te perdoret nje klase abstrakte per materialet dhe nje interface per huazimin dhe kthimin e tyre.
- Llogaritja e denimit te realizohet duke perdorur polimorfizmin.
- Te perdoren custom exceptions per ID te perseritur, material qe nuk ekziston, huazim te dyfishte, kthim te nje materiali qe nuk eshte i huazuar dhe numer negativ te diteve.
- Ne rast te gabimeve te validimit, statusi i huazimit nuk duhet te ndryshoje.
- Te dhenat, lloji dhe statusi i materialeve te ruhen ne file me `FileWriter` dhe te lexohen me `Scanner`.
- Te perdoren klasat Service per logjiken e biznesit dhe Repository per komunikim me file.

Testoni funksionalitetet dhe rastet e gabimeve ne metoden `main()`, duke perdorur `try-catch`.

Nuk kerkohet menu interaktive ose GUI.
