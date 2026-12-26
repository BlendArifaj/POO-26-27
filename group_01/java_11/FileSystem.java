package group_01.java_11;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// File, FileWriter, Scanner
public class FileSystem {
    public static void main(String[] args) {
        File file = new File("file_system.txt");
        if(file.exists()){
            System.out.println(file.getPath());
            System.out.println(file.length());
        }else{
            try{
                boolean fileCreated = file.createNewFile();
                if(fileCreated)
                    System.out.println("File is created successfully!");

            }catch (IOException ioe){
                System.out.println("IOException: " + ioe.getMessage());
            }
        }

        try(
                FileWriter fw = new FileWriter(file, true);
                FileWriter fw2 = new FileWriter(file, true);
        ){
            fw.write("Second line \n");
        }catch (IOException ioe){

        }

        FileWriter fw = null;
        try{
//            FileWriter fw = new FileWriter("file_system.txt");
            fw = new FileWriter(file, true);
            fw.write("First line!\n");
            fw.close();
        }catch (IOException ioe){

        }finally {
            if(fw != null){
                try {
                    fw.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        try(
                Scanner scanner = new Scanner(file);
                ){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                System.out.println(line);
            }

        }catch (IOException ioe){

        }

    }
}
