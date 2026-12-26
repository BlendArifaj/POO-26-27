package group_05.java_11;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// File, FileWriter, Scanner
public class FileSystem {
    public static void main(String[] args){
        File file = new File("group_05_file.txt");
        if(file.exists()){
            System.out.println("Length: " + file.length());
            System.out.println("Path: " + file.getPath());
        }else{
            try{
                boolean created = file.createNewFile();
                if(created)
                    System.out.println("File created!");
            }catch (IOException ioe){
                System.out.println("IOException: " + ioe.getMessage());
            }
        }

        try(
                FileWriter fw = new FileWriter(file, true);
                Scanner sc = new Scanner(file);
                ){
            fw.write("Group 05 - line 1!\n");
            fw.write("Group 05 - line 2!\n");
            fw.write("Group 05 - line 3!\n");
        }catch (IOException e){

        }

        FileWriter fw = null;
        try{
            fw = new FileWriter(file, true);
//            FileWriter fw = new FileWriter("group_05_file.txt");
            fw.write("Group 05 - line 1!\n");
            fw.write("Group 05 - line 2!\n");
            fw.write("Group 05 - line 3!\n");

            fw.close();
        }catch (IOException e){

        }finally {
            if(fw != null){
                try{
                    fw.close();
                }catch (IOException e){

                }
            }
        }

        try(Scanner sc = new Scanner(file)){
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }catch (IOException e){

        }



    }
}
