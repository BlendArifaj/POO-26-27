# Detyra - Transaksionet bankare

Te krijohet nje program ne Java qe lexon llogarite bankare dhe transaksionet e tyre nga file `accounts.txt`.

## Formati i file

```text
{id}-{owner};{type}-{amount};{type}-{amount};...
```

Shembull:

```text
101-Arta Krasniqi;DEPOSIT-200;WITHDRAW-50;DEPOSIT-100
102-Erion Gashi;DEPOSIT-300;WITHDRAW-120
103-Sara Berisha;DEPOSIT-500;WITHDRAW-100
```

## Kerkesat

- Te lexohen te dhenat me `Scanner` dhe te krijohet nje objekt per secilen llogari, se bashku me transaksionet e saj.
- Te llogaritet bilanci i seciles llogari, duke filluar nga zero dhe duke perpunuar transaksionet sipas rendit.
- Te mundesohet shtimi i nje transaksioni per nje llogari ekzistuese. Shuma duhet te jete pozitive dhe terheqja nuk duhet ta tejkaloje bilancin.
- Pas ndryshimeve, te ruhen te dhenat ne te njejtin format me `FileWriter`.

Testoni funksionalitetet ne `main()`.

**Kerkese shtese:** Te gjendet llogaria me bilancin me te larte.
