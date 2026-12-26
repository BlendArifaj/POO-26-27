package group_05.java_11;

// ArithmeticException -> RuntimeException -> Exception
// DivideByZeroException -> ArithmeticException
// IOException -> Exception
// NotaException

import java.util.ArrayList;

class NotaException extends Exception{ // RuntimeException
    private int nota;

    public NotaException(int nota){
        this.nota = nota;
        this.handlePreException();
    }

    @Override
    public String getMessage(){
        return "Invalid grade: " + this.nota;
    }

    public void handlePreException(){
        // logic
    }

}

class SEMS{
    public static ArrayList<String> notaExceptions = new ArrayList<>();

    public static void vendosNoten(int nota) throws NotaException{
        if(nota < 5 || nota > 10){
            throw new NotaException(nota);
        }
    }
}

public class Main {
    public static void main(String[] args){
        System.out.println("Welcome to MyAPP!");
        // logic ...

//        int value = scanner.nextInt();

        int[] numrat = new int[2];
        try{
            System.out.println("Value: " + (100/ 10));
            numrat[2] = 10;
        }
        catch (ArithmeticException ae){
            System.out.println("Gabim: " + ae.getMessage());
        }catch (IndexOutOfBoundsException io){
            System.out.println("Gabim ne index: " + io.getMessage());
        }
        finally {
            System.out.println("Finally!");
        }

        try{
            SEMS.vendosNoten(10);
        }catch (RuntimeException ne){

        }catch (NotaException ne){

        }



        // logic ...
        System.out.println("2026 @ MyAPP");
    }
}
