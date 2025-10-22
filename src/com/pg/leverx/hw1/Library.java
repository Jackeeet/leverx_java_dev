package com.pg.leverx.hw1;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Random;

public class Library {

    private static final ArrayList<Author> authors;
    private static final ArrayList<Book> books;

    static {
        // local class for encapsulating random generation logic
        class RandomDataGenerator {
            private final Random numGenerator;
            private final RandomStringUtils stringGenerator;

            RandomDataGenerator() {
                this.numGenerator = new Random();
                this.stringGenerator = RandomStringUtils.insecure();
            }

            public int getBoundedInt(int lowerBound, int upperBound) {
                return this.numGenerator.nextInt(lowerBound, upperBound);
            }

            public String getString(int minLength, int maxLength, boolean alphanumeric) {
                return alphanumeric ?
                        this.stringGenerator.nextAlphanumeric(minLength, maxLength) :
                        this.stringGenerator.nextAlphabetic(minLength, maxLength);
            }
        }

        var gen = new RandomDataGenerator();
        authors = new ArrayList<>();
        int authorCount = gen.getBoundedInt(0, 4);
        for (int i = 0; i < authorCount; i++) {
            String randomName = gen.getString(2, 10, false);
            String randomSurname = gen.getString(3, 15, false);
            authors.add(new Author(randomName, randomSurname));
        }

        books = new ArrayList<>();
        for (Author author : authors) {
            int bookCount = gen.getBoundedInt(1, 5);
            for (int i = 0; i < bookCount; i++) {
                int bookCopyCount = gen.getBoundedInt(1, 3);
                String bookTitle = gen.getString(3, 15, true);
                books.add(new Book(bookTitle, author, bookCopyCount));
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
                    System.out.println("Accepted list values are \"books\" for a list of books, " +
                            "\"authors\" for a list of authors, " +
                            "and \"newspapers\" for the library newspaper."
                    );
                    break;
                case "books":
                    System.out.println(getHeader(Library.books.size(), "books"));
                    for (Book book : Library.books) {
                        System.out.println(book.getFormattedTitleAuthorAndCopies());
                    }
                    break;
                case "newspapers":
                    // creating an anonymous class to create one instance of a custom library item
                    LibraryItem newspaper = new LibraryItem() {
                        @Override
                        public String getTitle() {
                            return "Library News";
                        }

                        @Override
                        public String getFormattedTitleAndAuthor() {
                            return this.getTitle() + ", The Library Press";
                        }
                    };
                    System.out.println(getHeader(1, "newspapers"));
                    System.out.println(newspaper.getFormattedTitleAndAuthor());
                    break;
                case "authors":
                    System.out.println(getHeader(Library.authors.size(), "authors"));
                    for (Author author : Library.authors) {
                        System.out.println(author.getFormattedNameSurname());
                    }
                    break;
                default:
                    System.out.println("Invalid argument. Expected \"books\", \"authors\", \"newspapers\", or \"help\".");
            }
        }
    }
}
