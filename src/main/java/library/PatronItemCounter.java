package library;

import java.util.ArrayList;

//holds how much of each item a patron has borrowed
public class PatronItemCounter {
    private Patron patron;
    private LibraryItem item;
    private int count;

    PatronItemCounter(Patron patron, LibraryItem item, int count) {
        this.patron = patron;
        this.item = item;
        this.count = count;
    }

    PatronItemCounter(Patron patron, LibraryItem item) {
        this(patron, item, 1);
    }

    public void decrementCount(int amt) {
        if (count - amt == 0) {
            patron.removeAllInstanceOfItem(this);

            ArrayList<Patron> patronsWhoBorrowed = item.getCheckedOutBy();
            patronsWhoBorrowed.remove(patron);
            item.setCheckedOutBy(patronsWhoBorrowed);
            return;
        }

        setCount(count - amt);

        //remove patron from checkedout by item if equal to zero
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {

        this.count = count;
    }

    public LibraryItem getItem() {
        return item;
    }

    public void setItem(LibraryItem item) {
        this.item = item;
    }

    public Patron getPatron() {
        return patron;
    }

    public void setPatron(Patron patron) {
        this.patron = patron;
    }
}
