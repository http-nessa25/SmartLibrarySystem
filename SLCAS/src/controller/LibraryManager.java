package controller;

import java.util.Stack;

import model.LibraryDatabase;
import model.LibraryItem;
import model.UserAccount;
import utils.FileManager;

public class LibraryManager {

    private LibraryDatabase database;
    private Stack<LibraryItem> undoStack;
    private LibraryItem[] frequentItemsCache;

    public LibraryManager() {

        database = (LibraryDatabase) FileManager.load("library.dat");

        if (database == null) {
            database = new LibraryDatabase();
        }

        undoStack = new Stack<>();
        frequentItemsCache = new LibraryItem[5];
    }

    public void addLibraryItem(LibraryItem item) {

        database.addLibraryItem(item);
        FileManager.save(database, "library.dat");

    }

    public void addUser(UserAccount user) {

        database.addUser(user);
        FileManager.save(database, "library.dat");

    }

    public LibraryItem findBookById(String id) {

        for (LibraryItem item : database.getLibraryItems()) {

            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }

        }

        return null;
    }

    public UserAccount findUserById(String id) {

        for (UserAccount user : database.getUsers()) {

            if (user.getUserId().equalsIgnoreCase(id)) {
                return user;
            }

        }

        return null;
    }

    public void deleteLibraryItem(LibraryItem item) {

        database.getLibraryItems().remove(item);

        undoStack.push(item);

        FileManager.save(database, "library.dat");

    }

    public void undoDelete() {

        if (!undoStack.isEmpty()) {

            LibraryItem item = undoStack.pop();

            database.addLibraryItem(item);

            FileManager.save(database, "library.dat");

        }

    }

    public void addToCache(LibraryItem item) {

        for (int i = 0; i < frequentItemsCache.length; i++) {

            if (frequentItemsCache[i] == null) {

                frequentItemsCache[i] = item;

                return;

            }

        }

    }

    public LibraryDatabase getDatabase() {
        return database;
    }

}