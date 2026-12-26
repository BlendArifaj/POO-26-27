package group_02.java_11;

// Exception
//      RuntimeException
//              ArithmeticException
//              ArrayIndexOutOfBoundsException
//      IOException

import java.io.FileWriter;
import java.io.IOException;

class NotaException extends Exception{
    // attrs...
    private int nota;
    public NotaException(int nota){
        this.nota = nota;
        this.handlePreException();
    }

    public String getMessage(){
        return "Nota " + this.nota + " is not valid!";
    }

    public void handlePreException(){
        try(FileWriter fw = new FileWriter("system_exceptions_02.txt", true)){
            fw.write(this.getMessage());
        }catch (IOException e){

        }

    }

}
public class Main {
    public static void nota(int nota) throws NotaException{
        if(nota < 5 || nota > 10){
            throw new NotaException(nota);
        }
    }

    public static void main(String[] args){
        System.out.println("Welcome to our app!");



        // logic ...
        try{
            System.out.println("Value: " + (100 / 0));

        }
        catch (Exception e){
            System.out.println("Gabim: " + e.getMessage());
        }finally {
            System.out.println("Finally!");
        }

        int nota = 8;

        try{
            nota(8);
        }catch (NotaException e){

        }

        // logic ...
        System.out.println("APP!");
    }
}
