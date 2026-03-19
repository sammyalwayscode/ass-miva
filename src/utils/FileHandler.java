package utils;

import model.*;
import java.io.*;
import java.util.*;

public class FileHandler {

    public static void save(List<LibraryItem> items) throws Exception {
        BufferedWriter writer = new BufferedWriter(new FileWriter("library.txt"));

        for (LibraryItem item : items) {
            writer.write(item.getTitle() + "," + item.getType());
            writer.newLine();
        }

        writer.close();
    }

    public static List<LibraryItem> load() throws Exception {
        List<LibraryItem> items = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("library.txt"));

        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            items.add(new Book(parts[0], "Unknown", 2020));
        }

        reader.close();
        return items;
    }
}