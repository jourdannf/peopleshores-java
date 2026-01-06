package library;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Book extends LibraryItem{
    private ArrayList<String> authors;
    private String AuthorsString = "";
    private String isbn;

    Book(String title, ArrayList<String> authors, String isbn, String type, int amount) {
        super(title, amount);

        this.authors = authors;
        this.isbn = isbn;
        generateAuthorsString();

    }

    Book(String title, ArrayList<String> authors, String isbn, String type) {
        super(title);

        this.authors = authors;
        this.isbn = isbn;
        generateAuthorsString();

    }

    private void generateAuthorsString (){
        String s = "";

        if (this.getAuthors().size() == 1) {
            s = this.authors.get(0);
        }else {
            for (int i = 0; i < this.getAuthors().size(); ++i) {

                if (i == this.getAuthors().size() - 1) {
                    s += "and " + this.authors.get(i);
                    break;
                }

                s += this.authors.get(i) + (this.getAuthors().size() > 2 ? ", " : " ");
            }
        }

        setAuthorsString(s);
    }

    public ArrayList<String> getAuthors() {
        return authors;
    }

    public void setAuthors(ArrayList<String> authors) {
        this.authors = authors;
    }

    public String getAuthorsString() {
        return AuthorsString;
    }

    public void setAuthorsString(String authorsString) {
        AuthorsString = authorsString;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return getTitle() + " by " + getAuthorsString() + ", ISBN " + getIsbn();
    }


}
