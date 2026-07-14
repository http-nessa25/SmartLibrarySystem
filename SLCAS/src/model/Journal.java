package model;

public class Journal extends LibraryItem implements Borrowable {

    private int volume;

    public Journal(String id, String title, String author, int year, String category, int volume) {
        super(id, title, author, year, category);
        this.volume = volume;
    }

    public int getVolume() {
        return volume;
    }

    @Override
    public void borrowItem() {
        System.out.println("Journal borrowed successfully.");
    }

    @Override
    public void returnItem() {
        System.out.println("Journal returned successfully.");
    }
}
    
