package library;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Book extends LibraryItem{
    private ArrayList<String> authors;
    private String AuthorsString = "";

    Book(String title, ArrayList<String> authors, String isbn, String type, int amount) {
        super(title, isbn, type, amount);

        this.authors = authors;
        generateAuthorsString();

    }

    Book(String title, ArrayList<String> authors, String isbn, String type) {
        super(title, isbn, type);

        this.authors = authors;
        generateAuthorsString();

    }

    private void generateAuthorsString (){
        String s = "";

        for (int i = 0; i < this.getAuthors().size(); ++i) {
            if (this.getAuthors().size() == 1) {
                s = this.authors.get(i);
                break;
            }

            if (i == this.getAuthors().size() - 1) {
                s += "and " + this.authors.get(i);
                break;
            }

            s += this.authors.get(i) + (this.getAuthors().size() > 2 ? ", " : " ");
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

    @Override
    public String toString() {
        return getTitle() + " by " + getAuthorsString() + ", ISBN " + getIsbn();
    }


}
