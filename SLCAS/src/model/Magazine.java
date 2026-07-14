package model;

public class Magazine extends LibraryItem implements Borrowable {

    private int issueNumber;

    public Magazine(String id, String title, String author, int year, String category, int issueNumber) {
        super(id, title, author, year, category);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

@Override
public void borrowItem() {
    System.out.println("Magazine borrowed successfully.");
}

@Override
public void returnItem() {
    System.out.println("Magazine returned successfully.");
}
}