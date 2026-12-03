package group_01.java_09;

import java.util.ArrayList;
import java.util.HashSet;

/*
Koncert -> numri i vendeve te lira, emri
        -> rezervo(Rezervimin obj)
Rezervimin -> kodi, vendet
 */
public class Detyra01 {
    public static void main(String[] args){
        Koncert koncert = new Koncert(10, "Koncerti FIEK");

        // Sistemi per rezervime
        Rezervimi rezervimi1 = new Rezervimi("A10", 5);
        Rezervimi rezervimi2 = new Rezervimi("B10", 4);
        Rezervimi rezervimi3 = new Rezervimi("A10", 2);
        Rezervimi rezervimi4 = new Rezervimi("A20", -5);
        Rezervimi rezervimi5 = new Rezervimi("B20", 3);

        koncert.rezervo(rezervimi1); // 5
        koncert.rezervo(rezervimi2); // 1
        koncert.rezervo(rezervimi3); // 1
        koncert.rezervo(rezervimi4); // 1
        koncert.rezervo(rezervimi5); // 1
        koncert.anuloRezervimin("A10"); // 6
        koncert.rezervo(rezervimi5); // 3
    }
}

class Rezervimi{
    private final String kodi;
    private final int vendet;
    public Rezervimi(String kodi, int vendet){
        this.kodi = kodi;
        this.vendet = vendet;
    }
    public String getKodi(){
        return this.kodi;
    }
    public int getVendet(){
        return this.vendet;
    }
}

class Koncert{
    private final int kapaciteti;
    private final String emri;
    // HashSet -> {kodeve}
    // ArrayList -> {rezervimeve}
    private final HashSet<String> kodet;
    private final ArrayList<Rezervimi> rezervimet;
    public Koncert(int kapaciteti, String emri){
        this.kapaciteti = kapaciteti;
        this.emri = emri;
        this.kodet = new HashSet<>();
        this.rezervimet = new ArrayList<>();
    }
    public boolean rezervo(Rezervimi rezervimi){
        // B20 / 3
        if(rezervimi.getVendet() <= 0){
            System.out.println("Numri i vendeve nuk eshte valid!");
            return false;
        }

        int vendetELira = this.vendetELira();
        if(vendetELira - rezervimi.getVendet() < 0){
            System.out.println("Nuk ka vende te lira te mjaftueshme!");
            return false;
        }
        // this.kodet.add("A20") -> true | false
        boolean codeExists = !this.kodet.add(rezervimi.getKodi());
        if(codeExists){
            System.out.println("Kodi eshte perdorur! Provoni nje kod tjeter!");
            return false;
        }

//        boolean codeAdded = this.kodet.add(rezervimi.getKodi());
//        if(!codeAdded){
//            System.out.println("Kodi eshte perdorur! Provoni nje kod tjeter!");
//            return false;
//        }

        this.rezervimet.add(rezervimi);
        System.out.println("Rezervimi u realizua me sukses!");
        this.shtypVendetELira();
        return true;
    }
    public int vendetELira(){
        int vendetERezervuara = 0;
        for(Rezervimi r : this.rezervimet){
            vendetERezervuara += r.getVendet();
        }
        return this.kapaciteti - vendetERezervuara;
    }
    public void anuloRezervimin(String kodi){
        boolean removed = this.kodet.remove(kodi);
        if(!removed){
            System.out.println("Kodi nuk eshte valid!");
            return;
        }
        for(Rezervimi r : this.rezervimet){
            if(r.getKodi().equals(kodi)){
                this.rezervimet.remove(r);
                System.out.println("Rezervimi u anulua me sukses!");
                break;
            }
        }
        this.shtypVendetELira();
    }
    public void shtypVendetELira(){
        System.out.println("Vendet e lira: " + this.vendetELira());
    }
    public String getEmri(){
        return this.emri;
    }

}
