package library;

import java.util.Scanner;

public class Library {
    private static Book[] books;

    public static void main(String[] args) {
        books = seedData();

        System.out.println("Welcome to Our Library!");
        System.out.println("""
                Available Actions: borrow, return, search
                Please enter your action:""");

        Scanner input = new Scanner(System.in);

        String action = input.nextLine();

        switch (action) {
            case "borrow":

                break;
            case "return":
                break;
            case "search":
                System.out.println("Enter the title of the book you're looking for: ");
                String target = input.nextLine();
                Book result = searchForBook(target);

                if (result != null) {
                    System.out.println(result);
                }else {
                    System.out.println("Book not found! Try searching for a different book. ");
                }
                break;
            default:
                break;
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

    public static Book searchForBook(String target) {
        for (Book b : books) {
            if (b == null) {
                break;
            }

            if (b.getTitle().equalsIgnoreCase(target)) {
                return b;
            }
        }

        return null;
    }
}
