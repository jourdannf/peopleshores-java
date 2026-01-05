package library;

import java.util.ArrayList;

public class Patron {
    private String name;
    private ArrayList<LibraryItem> borrowedItems = new ArrayList<LibraryItem>();
    private int borrowedIdx = 0;

    Patron(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public void setBorrowedItems(ArrayList<LibraryItem> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }

    public int getBorrowedIdx() {
        return borrowedIdx;
    }

    public void setBorrowedIdx(int borrowedIdx) {
        this.borrowedIdx = borrowedIdx;
    }
}
