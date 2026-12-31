# Detyra - Ruajtja e te dhenave te studenteve

Te krijohet nje program ne Java qe mundeson ruajtjen e te dhenave te studenteve. 
Cdo student ka nje ID, emer dhe mbiemer.

Programi duhet te ofroje dy menyra te ruajtjes:
- Ne nje file tekstual duke perdorur `FileWriter`.
- Ne databazen PostgreSQL duke perdorur JDBC dhe `Statement`.

## Kerkesat

- Te perdoret nje interface i perbashket me dy implementime, nga nje per secilen menyre te ruajtjes.
- Pjesa e programit qe merret me regjistrimin e studentit nuk duhet te varet nga menyra e ruajtjes.
- Para ruajtjes, te validohet qe ID-ja eshte pozitive dhe emri dhe mbiemri nuk jane bosh.
- Te trajtohen gabimet qe mund te ndodhin gjate ruajtjes.
- Te perdoren klasat Service per logjiken e biznesit dhe Repository per komunikim me databazen ose file.

Testoni te dy menyrat e ruajtjes ne metoden `main()`, pa ndryshuar logjiken e regjistrimit te studentit.