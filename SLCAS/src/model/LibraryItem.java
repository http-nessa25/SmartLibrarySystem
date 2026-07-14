package model;
import java.io.Serializable;
public abstract class LibraryItem implements Serializable {

    private String id;
    private String title;
    private String author;
    private int year;
    private String category;
    private boolean available;

    public LibraryItem(String id, String title, String author, int year, String category) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.category = category;
        this.available = true;
    }
 public String getId() {
        return id;
    }
    public String getTitle() {
    return title;
}

public String getAuthor() {
    return author;
}

public int getYear() {
    return year;
}

public String getCategory() {
    return category;
}

public boolean isAvailable() {
    return available;
}
public void setAvailable(boolean available) {
    this.available = available;
}


}