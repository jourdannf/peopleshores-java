package library;

import java.util.ArrayList;

abstract public class LibraryItem {
    private String title;
    private boolean available;
    private ArrayList<Patron> checkedOutBy = new ArrayList<Patron>();
    private int amount;

    LibraryItem(String title, int amount) {
        this.title = title;
        this.available = true;
        this.amount = amount;
    }

    LibraryItem(String title) {
        this(title, 5);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
