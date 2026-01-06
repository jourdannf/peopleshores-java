package library;

import java.util.ArrayList;

public class LibraryItem {
    private String title;
    private boolean available;
    private ArrayList<Patron> checkedOutBy = new ArrayList<Patron>();
    private String isbn;
    private String type;
    private int amount;

    LibraryItem(String title, String isbn, String type, int amount) {
        this.title = title;
        this.available = true;
        this.isbn = isbn;
        this.type = type;
        this.amount = amount;
    }

    LibraryItem(String title, String isbn, String type) {
        this(title, isbn, type, 5);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean getAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public ArrayList<Patron> getCheckedOutBy() {
        return checkedOutBy;
    }

    public void setCheckedOutBy(ArrayList<Patron> checkedOutBy) {
        this.checkedOutBy = checkedOutBy;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getAmount() {

        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
