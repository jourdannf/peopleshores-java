package library;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Library {
    private static ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();
    private static Patron currentPatron;
    private static ArrayList<Patron> allPatrons = new ArrayList<Patron>();
    private static boolean keepAsking = true;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        items = seedData();

        System.out.println("Welcome to Our Library!");

        while (keepAsking) {
            System.out.println("""
                Available Actions: register, borrow, return, search, set active patron, add a new item
                Please enter your action:""");


            String action = input.nextLine();
            String target;
            String name;

            switch (action) {
                case "borrow":
                    if (currentPatron == null) {
                        System.out.println("There's currently no active patron. Please set an active patron to perform this action.");
                        break;
                    }

                    System.out.println("Which item did you want to borrow? ");
                    target = input.nextLine();

                    handleExchange(target, action);

                    break;
                case "return":
                    if (currentPatron == null) {
                        System.out.println("There's currently no active patron. Please set an active patron to perform this action.");
                        break;
                    }

                    System.out.println("Which book did you want to return? ");
                    target = input.nextLine();

                    handleExchange(target, action);

                    break;
                case "search":
                    System.out.println("Enter the title of the item you're looking for: ");
                    target = input.nextLine();
                    LibraryItem result = searchForItem(target);

                    if (result != null) {
                        System.out.println(result + (result.getAvailable() ? " is not borrowed." : " is borrowed by " + result.getCheckedOutBy().getName()));
                    }else {
                        printOutOptions(target);
//                        System.out.println("Item not found! Try searching for an item with a different title. ");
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
                        System.out.println("The current patron you're attending to is: " + currentPatron.getName());
                    }else {
                        System.out.println("That patron is not in our system. Please try registering them. ");
                    }
                    break;
                case "add a new item":
                    System.out.println("What kind of item did you want to add? \n(book, cd, dvd)");
                    String itemType = input.nextLine();

                    System.out.println("What's the title of the " + itemType.toLowerCase() + " you want to add?");
                    String title = input.nextLine();

                    System.out.println("What's the ISBN of the " + itemType.toLowerCase() + " you want to add? ");
                    String isbn = input.nextLine();

                    LibraryItem newItem = null;

                    switch (itemType) {
                        case "book":

                            boolean keepAddingAuthors = true;
                            ArrayList<String> authors = new ArrayList<String>();

                            while (keepAddingAuthors) {
                                System.out.println("Who's the author of the book you want to add? ");
                                authors.add(input.nextLine());

                                System.out.println("Are there any more authors you want to add? (y/n)");
                                //check for yes or no answer

                                keepAddingAuthors = input.nextLine().equalsIgnoreCase("y");
                            }

                            newItem = new Book(title, authors, isbn, "book");

                            break;
                        case "cd":
                        case "dvd":
                            System.out.println("How long is the " + title + "? (Enter the amount of minutes in numerical format)");
                            double runningTime = input.nextInt();
                            input.nextLine();

                            System.out.println("What's the genre of the " + title + "?");
                            String genre = input.nextLine();

                            if (itemType.equalsIgnoreCase("cd")) {
                                System.out.println("Who's the artist who made " + title + "?");
                                String artist = input.nextLine();

                                System.out.println("How many tracks are on " + title + "? (Enter the amount of tracks in numerical format)");
                                int numOfTracks = input.nextInt();
                                input.nextLine();

                                newItem = new CD(title, artist, runningTime, genre, numOfTracks, isbn, "cd");
                            }else {
                                System.out.println("Is the dvd a movie or show? (movie/show)");
                                String format = input.nextLine();

                                while (!(format.equalsIgnoreCase("movie") || format.equalsIgnoreCase("show"))) {
                                    System.out.println("Invalid input. Please enter if the dvd is a show or a movie.");
                                    format = input.nextLine();
                                }

                                System.out.println("What resolution is " + title + "? (Enter only the numerical value)");
                                int resolution = input.nextInt();

                                newItem = new DVD(title, runningTime, format, genre, resolution, isbn, "dvd");
                            }
                            break;
                        default:
                            System.out.println("We don't accept that type of item here.");
                            break;
                    }

                    if (newItem != null) {
                        items.add(newItem);
                        System.out.println(title + " has successfully been added to our library system.");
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

    private static ArrayList<LibraryItem> seedData() {
        ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();

        String[] titles = {"Meeting the Universe Halfway", "The Programmer's Brain", "Blindsight", "Test Driven Development", "This Is How You Lose the Time War"};
        String[][] authors = {{"Karen Barad"}, {"Felienne Hermans"}, {"Peter Watts"}, {"Kent Beck"}, {"Amal El-Mohtar", "Max Gladstone"}};
        String[] isbns = {"978-0822339175", "978-1617298677", "978-1250237484", "978-0321146533", "978-1529405231"};

        for (int i = 0; i < titles.length; ++i) { // update to array list for authors

            items.add(new Book(titles[i], new ArrayList<String>(Arrays.asList(authors[i])), isbns[i], "book"));
        }
        return items;
    }

    public static LibraryItem searchForItem(String target) {
        target = target.toLowerCase();

        for (LibraryItem item : items) {
            String title = item.getTitle().toLowerCase();

            if (title.equalsIgnoreCase(target)) {
                return item;
            }

            if (item.getType().equalsIgnoreCase("book")) {
                Book b = (Book) item;

                for (String a: b.getAuthors()) {
                    if (a.equalsIgnoreCase(target)) {
                        return item;
                    }
                }
            }
        }

        return null;
    }

    public static void handleExchange(String bookTitle, String type) {

        LibraryItem borrowedItem = searchForItem(bookTitle);
        ArrayList<LibraryItem> patronBorrowedItems = currentPatron.getBorrowedItems();

        if (borrowedItem == null) {
            System.out.println("We don't have that book in our library. \nPlease try to " + type
                    + " a book that's available in our library.");
        }else {

            boolean avail = borrowedItem.getAvailable();

            if (type.equalsIgnoreCase("borrow")) {
                if (!avail) {
                    System.out.println(currentPatron.getName() + " cannot borrow this book.");
                    if (currentPatron.getBorrowedItems().contains(borrowedItem)) {
                        System.out.println("Tom has already checked out this book.");
                    }else {
                        System.out.println("It's currently checked out.");
                    }

                    return;
                }
            }else {
                if (avail) {
                    System.out.println("Sorry, we currently have this book in stock. " + currentPatron.getName() + " cannot return this book here.");
                    return;
                }else {
                    if (!currentPatron.getBorrowedItems().contains(borrowedItem)) {
                        System.out.println("Sorry, we don't have " + currentPatron.getName() + " listed as the person who checked out this book. \nThey need to return a different book.");
                        return;
                    }
                }
            }

            if(patronBorrowedItems.contains(borrowedItem)) {//return
                patronBorrowedItems.remove(borrowedItem);
                borrowedItem.setCheckedOutBy(null);
                System.out.println(borrowedItem.getTitle() + " has been successfully returned.");
            }else {//borrow
                patronBorrowedItems.add(borrowedItem);
                borrowedItem.setCheckedOutBy(currentPatron);

                System.out.println("Borrow of " + borrowedItem.getTitle() + " is complete!");
            }

            borrowedItem.setAvailable(!avail);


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

    public static void printOutOptions(String target) {
        target = target.toLowerCase();
        boolean possibleItemsFound = false;
        String possibleItems = "";

        System.out.println("Item not found.");

        for (LibraryItem item : items) {
            String title = item.getTitle().toLowerCase();

            if (title.contains(target)) {
                possibleItemsFound = true;
                possibleItems += item.toString() + "\n";
            }

            if (item.getType().equalsIgnoreCase("book")) {
                Book b = (Book) item;

                for (String a : b.getAuthors()) {
                    a = a.toLowerCase();

                    if (a.contains(target)) {
                        possibleItemsFound = true;
                        possibleItems += item.toString() + "\n";
                    }
                }
            }
        }

        System.out.println(possibleItemsFound ?
                "Did you mean to search for one of these items?\n" + possibleItems.trim() :
                "Try searching for an item with a different title or author. ");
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
