package de.kuchengames.city.gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Gson {

    private final com.google.gson.Gson gson = new com.google.gson.Gson();

    public void toJson(File file, Object value) {
        try(FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.write(gson.toJson(value));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T fromJson(File file, Class<T> clazz) {
        try(FileReader fileReader = new FileReader(file)) {
            return gson.fromJson(fileReader, clazz);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
