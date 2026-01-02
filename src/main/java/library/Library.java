package library;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private static ArrayList<Book> books = new ArrayList<Book>();
    private static Patron currentPatron;
    private static ArrayList<Patron> allPatrons = new ArrayList<Patron>();
    private static boolean keepAsking = true;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        books = seedData();

        System.out.println("Welcome to Our Library!");

        while (keepAsking) {
            System.out.println("""
                Available Actions: register, borrow, return, search, set active patron
                Please enter your action:""");


            String action = input.nextLine();
            String target;
            String name;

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
                case "register":
                    System.out.println("Enter the name of the new patron: ");
                    name = input.nextLine();
                    registerPatron(name);
                    break;
                case "set active patron":
                    System.out.println("Who's the current patron that you're attending to? ");
                    name = input.nextLine();
                    Patron p = searchForPatron(name);

                    if (p != null) {
                        setCurrentPatron(p);
                        System.out.println("Okay, the current patron you're attending to is: " + currentPatron.getName());
                    }else {
                        System.out.println("That patron is not in our system. Please try registering them. ");
                    }
                    break;
                case "exit":
                    keepAsking = false;
                    break;
                default:
                    break;
            }
        }



    }

    private static ArrayList<Book> seedData() {
        ArrayList<Book> books = new ArrayList<Book>();

        String[] titles = {"Meeting the Universe Halfway", "The Programmer's Brain", "Test Driven Development", "This Is How You Lose the Time War"};
        String[] authors = {"Karen Barad", "Felienne Hermans", "Peter Watts", "Kent Beck", "Amal El-Mohtar and Max Gladstone"};
        String[] isbns = {"978-0822339175", "978-1617298677", "978-1250237484", "978-0321146533", "978-1529405231"};

        for (int i = 0; i < titles.length; ++i) {
            books.add(new Book(titles[i], authors[i], isbns[i]));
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
        boolean firstNull = false;
        int firstNullIdx = 0;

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
                //Borrow adds to patron's borrowed books and return removes it
                //search for book and if it's found remove it, otherwise add it

                ArrayList<Book> patronBorrowedBooks = currentPatron.getBorrowedBooks();

                //NOTE: Different implementation needs to be done
                if(patronBorrowedBooks != null && patronBorrowedBooks.contains(borrowedBook)) {
                    patronBorrowedBooks.remove(borrowedBook);
                }else {
                    patronBorrowedBooks.add(borrowedBook);
                }

                System.out.println("Ok, " + type + " is complete.");
            }

            borrowedBook.setAvailable(!avail);

//            boolean available = borrowedBook.getAvailable();

        }
    }

    public static void registerPatron(String name) {
        allPatrons.add(new Patron(name));

        System.out.println("Okay, " + name + ", you've been registered.");
    }

    public static Patron searchForPatron(String name) {
        for (Patron p : allPatrons) {
            if (p == null) {
                break;
            }

            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }

        return null;
    }

    public static Patron getCurrentPatron() {
        return currentPatron;
    }

    public static void setCurrentPatron(Patron currentPatron) {
        Library.currentPatron = currentPatron;
    }

    public static ArrayList<Patron> getAllPatrons() {
        return allPatrons;
    }

    public static void setAllPatrons(ArrayList<Patron> allPatrons) {
        Library.allPatrons = allPatrons;
    }


}
