package library;

import java.util.Scanner;

public class Library {
    private static Book[] books;
    private static Patron currentPatron;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        books = seedData();

        System.out.println("Welcome to Our Library!");
        System.out.println("Before we begin, please register your account to gain access to our library.");
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        registerUser(name);

        System.out.println("""
                Available Actions: borrow, return, search
                Please enter your action:""");


        String action = input.nextLine();
        String target;

        switch (action) {
            case "borrow":
                System.out.println("Which book did you want to borrow? ");
                target = input.nextLine();

                handleExchange(target, action);

                break;
            case "return":
                System.out.println("Which book did you want to return? ");
                target = input.nextLine();

                handleExchange(target, action);

                break;
            case "search":
                System.out.println("Enter the title of the book you're looking for: ");
                target = input.nextLine();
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

    public static void handleExchange(String bookTitle, String type) {

        Book borrowedBook = searchForBook(bookTitle);

        if (borrowedBook == null) {
            System.out.println("We don't have that book in our library. \nPlease try to " + type
                    + " a book that's available in our library.");
        }else {

            boolean avail = borrowedBook.getAvailable();

            if (type.equalsIgnoreCase("borrow") && !avail) {
                System.out.println("Sorry, that book isn't available. Try borrowing a different book.");
                return;
            } else if (type.equalsIgnoreCase("return") && avail) {
                System.out.println("Sorry, we currently have this book in stock. You're returning this book to the wrong library.");
                return;
            } else {
                System.out.println("Ok, " + type + " is complete.");
            }

            boolean available = borrowedBook.getAvailable();

        }
    }

    public static void registerUser(String name) {
        Patron newUser = new Patron(name);
        setCurrentPatron(newUser);

        System.out.println("Okay, " + currentPatron.getName() + ", you've been registered.");
    }

    public static Patron getCurrentPatron() {
        return currentPatron;
    }

    public static void setCurrentPatron(Patron currentPatron) {
        Library.currentPatron = currentPatron;
    }
}
