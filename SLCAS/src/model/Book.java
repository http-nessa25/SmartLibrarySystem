package model;

import java.util.LinkedList;
import java.util.Queue;

public class Book extends LibraryItem implements Borrowable {

    private String isbn;
    private Queue<UserAccount> reservationQueue;

    public Book(String id, String title, String author, int year,
                String category, String isbn) {

        super(id, title, author, year, category);

        this.isbn = isbn;
        reservationQueue = new LinkedList<>();

    }

    @Override
    public void borrowItem() {
        setAvailable(false);
    }

    @Override
    public void returnItem() {
        setAvailable(true);
    }

    public void addToReservationQueue(UserAccount user) {
        reservationQueue.offer(user);
    }

    public UserAccount getNextReservedUser() {
        return reservationQueue.poll();
    }

    public boolean hasReservations() {
        return !reservationQueue.isEmpty();
    }

    public String getIsbn() {
        return isbn;
    }

}