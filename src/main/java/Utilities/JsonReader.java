package Utilities;

import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class JsonReader {
    public static User getUserFromJson(String filePath) throws FileNotFoundException {
        User user = null;
        Gson g= new Gson();

        try {
            FileReader reader = new FileReader(filePath);
            user = g.fromJson(reader, User.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return user;
    }
}
