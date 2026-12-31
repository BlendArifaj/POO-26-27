# Detyra - Menaxhimi i transaksioneve bankare

Te krijohet nje program ne Java qe mundeson menaxhimin e llogarive bankare. Cdo llogari ka nje numer unik, emrin e pronarit dhe bilancin aktual.

Programi duhet te mundesoje depozitimin dhe terheqjen e parave, si dhe ruajtjen e transaksioneve te suksesshme. Cdo transaksion permban numrin e llogarise, llojin e transaksionit dhe shumen.

## Kerkesat

- Shuma e depozitimit ose terheqjes duhet te jete me e madhe se zero.
- Nuk lejohet terheqja e nje shume me te madhe se bilanci aktual.
- Te krijohen custom exceptions per shume te pavlefshme dhe bilanc te pamjaftueshem.
- Ne rast te gabimeve te validimit, bilanci nuk duhet te ndryshoje dhe transaksioni nuk duhet te ruhet.
- Transaksionet te ruhen ne file tekstual me `FileWriter` ose ne PostgreSQL me JDBC dhe `Statement`. Te perdoret nje interface i perbashket me dy implementime.
- Te perdoren klasat Service per logjiken e biznesit dhe Repository per ruajtjen e transaksioneve.

Llogarite bankare mund te mbahen ne memorie.

Testoni ne `main()` transaksionet e suksesshme dhe rastet e gabimeve duke perdorur `try-catch`. Pas nje gabimi, programi duhet te mund te vazhdoje me transaksionet e tjera.
