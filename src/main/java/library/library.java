package library;

public class library {
    public static void main(String[] args) {
        Book [] books = seedData();

        for (Book b : books) {
            if (b == null) {
                break;
            }

            System.out.println(b);
        }

    }

    private static Book[] seedData() {
        Book[] books = new Book[1000];

        String[] titles = {"Meeting the Universe Halfway", "The Programmer's Brain", "Test Driven Development", "This Is How You Lose the Time War"};
        String[] authors = {"Karen Barad", "Felienne Hermans", "Peter Watts", "Kent Beck", "Amal El-Mohtar and Max Gladstone"};
        String[] isbns = {"978-0822339175", "978-1617298677", "978-1250237484", "978-0321146533", "978-1529405231"};

        for (int i = 0; i < titles.length; ++i) {
            books[i] = new Book(titles[i], authors[i], isbns[i]);
        }

        return books;
    }
}
