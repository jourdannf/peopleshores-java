package library;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Book extends LibraryItem{
    private ArrayList<String> authors;
    private String AuthorsString = "";

    Book(String title, ArrayList<String> author, String isbn) {
        super(title, isbn);


        this.authors = author;

    }

    private void generateAuthorsString (){
        String s = "";

        for (int i = 0; i < this.getAuthors().size(); ++i) {
            if (i == this.getAuthors().size() - 1) {
                s += " and " + this.authors.get(i);
            }

            s += this.authors.get(i) + (this.getAuthors().size() > 2 ? ", " : "");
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
