package model;

import java.util.ArrayList;
import java.io.Serializable;

public class LibraryDatabase implements Serializable {
    private ArrayList<LibraryItem> libraryItems;
    private ArrayList<UserAccount> users;

    public LibraryDatabase() {

        libraryItems = new ArrayList<>();
        users = new ArrayList<>();

    }
public void addLibraryItem(LibraryItem item) {
    libraryItems.add(item);
}

public void addUser(UserAccount user) {
    users.add(user);
}
public ArrayList<LibraryItem> getLibraryItems() {
    return libraryItems;
}

public ArrayList<UserAccount> getUsers() {
    return users;
}

}