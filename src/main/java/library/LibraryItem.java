package library;

public class LibraryItem {
    private String title;
    private boolean available;
    private Patron checkedOutBy;
    private String isbn;
    private String type;
    private int limit;

    LibraryItem(String title, String isbn, String type, int limit) {
        this.title = title;
        this.available = true;
        this.isbn = isbn;
        this.type = type;
        this.limit = limit;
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

    public Patron getCheckedOutBy() {
        return checkedOutBy;
    }

    public void setCheckedOutBy(Patron checkedOutBy) {
        this.checkedOutBy = checkedOutBy;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getLimit() {

        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }
}
