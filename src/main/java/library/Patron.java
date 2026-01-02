package library;

import java.util.ArrayList;

public class Patron {
    private String name;
    private ArrayList<Book> borrowedBooks = new ArrayList<Book>();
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

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(ArrayList<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public int getBorrowedIdx() {
        return borrowedIdx;
    }

    public void setBorrowedIdx(int borrowedIdx) {
        this.borrowedIdx = borrowedIdx;
    }
}
