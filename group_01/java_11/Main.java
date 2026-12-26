package group_01.java_11;

// Exception
//      RuntimeException
//          ArithmeticException
// IOException


import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void customLogic(int number) throws CustomException{
        // logic
        if(number < 5){
            throw new CustomException("Number is less than 5");
        }
    }
    public static void main(String[] args){
        System.out.println("UP App");
        // logic

        try{
            customLogic(4);
            System.out.println("Vlera: " + (100 / 0));
        }catch (ArithmeticException ae){
            System.out.println("Ka ndodhur nje gabim aritmetik: " + ae.getMessage());
        }catch (CustomException e){

        }
        finally {
            System.out.println("Finally");
        }


        //logic
        System.out.println("UP App");
    }
}

class CustomException extends Exception{
    // attrs

    public CustomException(String message){
        super(message);
        this.customLogic();
    }

    public CustomException(){
        super("Custom exception");
        this.customLogic();
    }

    public void customLogic(){
        try(FileWriter fw = new FileWriter("system_exceptions.txt", true)){
            fw.write(this.getMessage());
        }catch (IOException ioe){
            System.out.println("Gabim: " + ioe.getMessage());
        }
    }


}
