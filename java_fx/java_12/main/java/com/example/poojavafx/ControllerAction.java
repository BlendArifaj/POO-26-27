package com.example.poojavafx;

import java.io.IOException;

public class ControllerAction {
    public static final String FILE_NAME = "create_users.txt";

    public static void saveObject(CreateUser user) throws IOException {
        FileHandler.writeToFile(FILE_NAME, user.toString());
    }
}
