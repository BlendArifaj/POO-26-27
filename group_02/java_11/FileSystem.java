package group_02.java_11;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// File, FileWriter, Scanner
public class FileSystem {
    public static void main(String[] args){
        File file = new File("file_system_02.txt");
        if(file.exists()){
            System.out.println("File path: " + file.getPath());
            System.out.println("File length: " + file.length());
        }else{
            try{
                boolean isFileCreated = file.createNewFile();
                if(isFileCreated){
                    System.out.println("File created!");
                }
            }catch (IOException ioe){
                System.out.println("Exception: " + ioe.getMessage());
            }
        }

        try(
                FileWriter fw = new FileWriter(file, true);
                ){
            fw.write("Try with resources!\n");
        }catch (IOException e){
            System.out.println("Exception: " + e.getMessage());
        }

        FileWriter fw = null;
        try{
//            FileWriter fw = new FileWriter("file_system_02.txt");
            fw = new FileWriter(file, true);
            fw.write("This is a new sentence 2!\n");
            fw.write("This is a new sentence 2!\n");
            fw.write("This is a new sentence 2!\n");
            fw.write("This is a new sentence 2!\n");
            fw.close();
        }catch (IOException ioe){
            System.out.println("Exception: " + ioe.getMessage());
        }finally {
            if(fw != null){
                try{
                    fw.close();
                }catch (IOException e){

                }
            }
        }

        try(Scanner scanner = new Scanner(file)){
            while(scanner.hasNextLine()){
                System.out.println(scanner.nextLine());
            }
        }catch (FileNotFoundException fe){
            System.out.println("File not found!");
        }



    }
}
