package controller;

import model.Book;
import model.UserAccount;

public class BorrowController {

    // Borrow a book
    public void borrowBook(Book book, UserAccount user) {

        if (book.isAvailable()) {

            book.borrowItem();
            user.borrowBook(book);

           System.out.println("Book borrowed successfully.");

        } else {

            book.addToReservationQueue(user);

            System.out.println("Book unavailable. User added to reservation queue.");

        }

    }

    // Return a book
    public void returnBook(Book book, UserAccount user) {

        book.returnItem();
        user.returnBook(book);

        System.out.println("Book returned successfully.");

        if (book.hasReservations()) {

            UserAccount nextUser = book.getNextReservedUser();

            borrowBook(book, nextUser);

            System.out.println("Book automatically issued to next user in queue.");

        }

    }

}