package library;

public class LibraryItem {
    private String title;
    private boolean available;
    private Patron checkedOutBy;
    private String isbn;

    LibraryItem(String title, String isbn) {
        this.title = title;
        this.available = true;
        this.isbn = isbn;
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

    public Patron getCheckedOutBy() {
        return checkedOutBy;
    }

    public void setCheckedOutBy(Patron checkedOutBy) {
        this.checkedOutBy = checkedOutBy;
    }
}
