package com.pg.leverx.hw1;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Random;

public class Library {

    private static final ArrayList<Author> authors;
    private static final ArrayList<Book> books;

    // in a real project, I'd initialize these object in a class with an interface
    // that mimics a database access interface, so that it would be easier to swap
    // out the mock data with data from a real database. But seeing as this is just
    // an exercise for creating some classes, I decided not to make it too complicated
    static {
        Random r = new Random();
        RandomStringUtils stringGenerator = RandomStringUtils.insecure();

        authors = new ArrayList<>();
        int authorCount = r.nextInt(4);
        for (int i = 0; i < authorCount; i++) {
            String randomName = stringGenerator.nextAlphabetic(2, 10);
            String randomSurname = stringGenerator.nextAlphabetic(3, 15);
            authors.add(new Author(randomName, randomSurname));
        }

        books = new ArrayList<>();
        for (Author author : authors) {
            int bookCount = r.nextInt(5);
            for (int i = 0; i < bookCount; i++) {
                String randomBookName = stringGenerator.nextAlphanumeric(3, 18);
                books.add(new Book(randomBookName, author));
            }
        }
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
