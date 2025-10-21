package com.pg.leverx.hw1;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private static final ArrayList<Author> authors;
    private static final ArrayList<Book> books;

    // in a real project, I'd initialize these object in a class with an interface
    // that mimics a database access interface, so that it would be easier to swap
    // out the mock data with data from a real database. But seeing as this is just
    // an exercise for creating some classes, I decided not to make it too complicated
    static {
        Author shakespeare = new Author("William", "Shakespeare");
        Author john = new Author("John", "Doe");
        authors = new ArrayList<>(List.of(john, shakespeare));

        books = new ArrayList<>();
        books.add(new Book("Hamlet - Part I", shakespeare));
        books.add(new Book("Hamlet - Part II", shakespeare));
        books.add(new Book("The first book", john));
        books.add(new Book("The second book (much better than the first one)", john));
        books.add(new Book("The third book", john));
    }

    private static String getHeader(int itemCount, String itemType) {
        return "There are " + itemCount + " " + itemType + " in the library";
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Expected an argument: com.pg.leverx.hw1.Library <list>");
        } else {
            switch (args[0]) {
                case "help":
                    System.out.println("Usage: com.pg.leverx.hw1.Library <list>");
                    System.out.println("Accepted list values are \"books\" for a list of books or \"authors\" for a list of authors.");
                    break;
                case "books":
                    System.out.println(getHeader(Library.books.size(), "books"));
                    for (Book book : Library.books) {
                        System.out.println(book.getFormattedTitleAndAuthor());
                    }
                    break;
                case "authors":
                    System.out.println(getHeader(Library.authors.size(), "authors"));
                    for (Author author : Library.authors) {
                        System.out.println(author.getFormattedNameSurname());
                    }
                    break;
                default:
                    System.out.println("Invalid argument. Expected \"books\", \"authors\", or \"help\".");
            }
        }
    }
}
