package library;

import java.util.ArrayList;

public class Patron {
    private String name;
    private ArrayList<PatronItemCount> borrowedItems = new ArrayList<PatronItemCount>();
    private int borrowedIdx = 0;

    Patron(String name) {
        this.name = name;
    }

    public PatronItemCount searchForBorrowedItem(LibraryItem item) {
        for (PatronItemCount i : borrowedItems) {
            if (i.getItem().getTitle().equalsIgnoreCase(item.getTitle())) { //create equals function for PatronItemCount
                return i;
            }
        }
        return null;
    }

    public void removeAllInstanceOfItem(PatronItemCount item) {
        borrowedItems.remove(item);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<PatronItemCount> getBorrowedItems() {
        return borrowedItems;
    }

    public void setBorrowedItems(ArrayList<PatronItemCount> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }

    public int getBorrowedIdx() {
        return borrowedIdx;
    }

    public void setBorrowedIdx(int borrowedIdx) {
        this.borrowedIdx = borrowedIdx;
    }
}
