package utils;

import java.io.*;
import java.util.ArrayList;

import model.LibraryItem;

public class FileHandler {

    // Save library items to a file
    public static void saveLibraryItems(ArrayList<LibraryItem> items, String fileName) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(fileName))) {

            output.writeObject(items);

            System.out.println("Library data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving library data.");

        }

    }

    // Load library items from a file
    @SuppressWarnings("unchecked")
    public static ArrayList<LibraryItem> loadLibraryItems(String fileName) {

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(fileName))) {

            return (ArrayList<LibraryItem>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("No previous library data found.");

            return new ArrayList<>();

        }

    }

}