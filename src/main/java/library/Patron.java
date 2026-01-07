package library;

import java.util.ArrayList;

public class Patron {
    private String name;
    private ArrayList<PatronItemCounter> borrowedItems = new ArrayList<PatronItemCounter>();
    private int borrowedIdx = 0;

    Patron(String name) {
        this.name = name;
    }

    public PatronItemCounter searchForBorrowedItem(LibraryItem item) {
        for (PatronItemCounter i : borrowedItems) {
            if (i.getItem().getTitle().equalsIgnoreCase(item.getTitle())) { //create equals function for PatronItemCount
                return i;
            }
        }
        return null;
    }

    public void removeAllInstanceOfItem(PatronItemCounter item) {
        borrowedItems.remove(item);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<PatronItemCounter> getBorrowedItems() {
        return borrowedItems;
    }

    public void setBorrowedItems(ArrayList<PatronItemCounter> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }

    public int getBorrowedIdx() {
        return borrowedIdx;
    }

    public void setBorrowedIdx(int borrowedIdx) {
        this.borrowedIdx = borrowedIdx;
    }
}
