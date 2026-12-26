package com.example.poojavafx;

import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {
    public static void writeToFile(String fileName, String content)
            throws IOException {
        try(FileWriter fw = new FileWriter(fileName, true)){
            fw.write(content);
        }
    }
}
