package group_01.java_09;

import java.util.ArrayList;

public class Detyra05 {
    public static void main(String[] args){
        LlogariteNoten.getNota(90);

        ProvimPaPerfunduar p1 = new ProvimPaPerfunduar();
        p1.lenda = "POO";
        p1.paraqitja = 1;

        ProvimPerfunduar p2 = new ProvimPerfunduar();
        p2.lenda = "KNK";
        p2.piket = 85;

        ProvimPerfunduar p3 = new ProvimPerfunduar();
        p3.lenda = "SSH";
        p3.piket = 55;

//        LlogariteNoten l = new LlogariteNoten();


    }
}

class Student{
    ArrayList<Provim> provimet = new ArrayList<>();

    public float notaMesatare(){
        int count = 0;
        float sum = 0.0f;
        for(Provim p : provimet){
            if(p instanceof ProvimPerfunduar){
                int nota = LlogariteNoten.getNota(((ProvimPerfunduar) p).piket);
                if(nota > 5){
                    count++;
                    sum += nota;
                }
            }
        }
        return sum/count;
    }
}

class Provim{
    String lenda;
}
class ProvimPaPerfunduar extends  Provim{
    int paraqitja;
}
class ProvimPerfunduar extends Provim{
    int piket;
}

class LlogariteNoten{
    private LlogariteNoten(){}
    public static int getNota(int piket){
        if(piket >= 90){
            return 10;
        }else if(piket >= 80){
            return 9;
        }else if(piket >= 70){
            return 8;
        }else if(piket >= 60){
            return 7;
        }else if(piket >= 50){
            return 6;
        }else{
            return 5;
        }
    }
}