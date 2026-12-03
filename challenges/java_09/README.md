## Detyra 01
Të krijohet programi në gjuhën programuese Java, duke u bazuar në paradigmen e programimit të orientuar
në objekte. Programi bazohet në logjikën e funksionimit të fakultetit. Klasa Fakulteti ka anëtarët e saj: id,
emri, adresa dhe stafi. Stafi i një fakulteti është një listë e punëtoreve që mund të jenë: staf akademik
(Profesor, Profesor Asistent ose Asistent) dhe staf administrativ - por të gjithë janë punëtorë të fakultetit.
Stafi i fakultetit duhet të përmbajë të dhënat si: id, emri dhe adresa, kurse për Stafin akademik duhet të
përmbajë të dhënat si titulli akademik dhe lenda (lënda të cilën e ligjëron), ndërsa stafi administrativ duhet
të përmbajë edhe vitin e fillimit të punës. Në rastin kur krijohet një instance e re e klases Fakulteti, lista e
stafit duhet të jetë e zbrazët dhe të ndryshojë përmes funksioneve: shtoStaf dhe largoStaf. Gjithashtu,
instanca e klases së Fakultetit duhet të përmbajë sjelljet si: shtypTeDhenatPerStafinAkademik,
shtypTeDhenatPerProfesoret dhe shtypTeDhenatPerStafinAdministrativ. Të gjitha variablat e klases
(duke përfshirë edhe konstruktorin) Fakultetit duhet të jenë private. Të krijohet struktura e detyrës së
përshkruar dhe pastaj ne programin main të përdoren metodat përkatëse.

## Detyra 02

Të krijohet klasa publike me emrin “Punetori”, e cila përmban variablat (atributet): IdPunetorit, emri, mbiemri dhe 
paga që nuk jenë të qasshme drejtpërdrejt nga jashtë klasës Punetori. Për qasje dhe modifikim të këtyre variablave 
të përdoren metodat publike “get” dhe “set”. Për të shmangur vlera të pa sakta metodat set të përmbajnë edhe kontroll 
validimi ashtu që variabla:  IDpunetorit të ketë vetëm numri dhe mos të ketë më shumë se 10 karaktere, variablat emri 
dhe mbiemri  të mos jetë "null" dhe as "bosh", ndërsa variabla paga mos të jet më e vogël se paga minimale në Kosovë 
(paga minimale në Kosovë është 350€).  Për shfaqjen e rezultatit në dalje me të dhënat e punëtorit IDpunetorit, emri, 
mbiemri dhe paga (jepni të dhënat të çfardoshme për një të punësuar) të krojohet objekti i klasës Punetori me emrin 
“objektPunetori”, duke vendosur vlerat përmes metodave set dhe duke i shfaqur ato në ekran përmes metodave get. 

## Detyra 03
Të krijohet klasa Studenti me anëtarët: ID (që përmban numrin e ID-së së studentit), emri (që përmban emrin e studentit) 
dhe provimet që është ArrayList dhe përmban provimet të cilat janë paraqitur për një afat të provimeve nga studenti. Klasa Studenti përmban metodat: shtypDetajet(), e cila i shtyp te gjitha detajet e klasës ne ekran, provimetEArdhshme(), e cila i shtyp në ekran provimet te cilat nuk jenë mbajtur ende dhe metoda notaMesatare() qe e llogarite notën mesatare te provimeve te kaluara. Një provim duhet te përmbaj të dhënat si: Lenda (qe e përmban titullin e lendes), semestri (që e përmban numrin e semestrit ne te cilin ligjërohet lënda). Një provim i përfunduar duhet te përmbaj numrin e pikëve te arritura ne provim, kurse një provim i cili nuk është përfunduar ende përmban numrin e paraqitjes së atij provimi. Për llogaritjen e notes, në bazë të pikëve të realizuara ne provim, të krijohet klasa statike LlogariteNoten, e cila e përmban metodën getNota(int piket).									[50 pikë]
      Kushtet shtesë:
      •	Te gjithë anëtaret e klasës Studenti, duke përfshirë edhe konstruktorët, duhet te jene privat.
      •	Klasa statike LlogariteNoten nuk duhet të mundësoj krijimin e objekteve
      •	Veçoritë e provimeve duhet te jenë private dhe
      •	Inicializimi i anëtareve për të gjitha klasavt duhet te behet përmes konstruktorit.
      Ne programin Main.java, te krijohet një instancë e klasës Studenti qe i përmban 3 provime. Dy provime duhet te jene te përfunduara me 70 dhe 90 pikë, kurse provimi tjetër do te mbahet pas 2 jave dhe është paraqitur për here te pare nga studenti. 
