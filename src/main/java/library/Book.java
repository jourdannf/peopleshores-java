package library;

public class Book extends LibraryItem{
    private String author;

    Book(String title, String author, String isbn) {
        super(title, isbn);


        this.author = author;

    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }


    @Override
    public String toString() {
        return getTitle() + " by " + this.author + ", ISBN " + getIsbn();
    }


}
