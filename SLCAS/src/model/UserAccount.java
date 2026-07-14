package model;

import java.util.ArrayList;

public class UserAccount {

    private String userId;
    private String name;
    private String email;
    private ArrayList<LibraryItem> borrowingHistory;

    public UserAccount(String userId, String name, String email) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.borrowingHistory = new ArrayList<>();

    }

    // Borrow a library item
    public void borrowBook(LibraryItem item) {
        borrowingHistory.add(item);
    }

    // Return a library item
    public void returnBook(LibraryItem item) {
        borrowingHistory.remove(item);
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<LibraryItem> getBorrowingHistory() {
        return borrowingHistory;
    }

}