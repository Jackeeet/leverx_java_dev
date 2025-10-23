package com.pg.leverx.hw1;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Library {
    private static final ArrayList<Author> authors;
    private static final ArrayList<Book> books;

    static {
        // same interface as the previous RandomDataGenerator class
        interface DataGenerator {
            int getBoundedInt(int lowerBound, int upperBound);

            String getString(int minLength, int maxLength, boolean alphanumeric);
        }

        // creating an instance of an anonymous class implementing the DataGenerator interface
        DataGenerator gen = new DataGenerator() {
            @Override
            public int getBoundedInt(int lowerBound, int upperBound) {
                return (new Random()).nextInt(lowerBound, upperBound);
            }

            @Override
            public String getString(int minLength, int maxLength, boolean alphanumeric) {
                return alphanumeric ?
                        (RandomStringUtils.insecure()).nextAlphanumeric(minLength, maxLength) :
                        (RandomStringUtils.insecure()).nextAlphabetic(minLength, maxLength);
            }
        };

        authors = new ArrayList<>();
        for (int i = 0; i < gen.getBoundedInt(0, 4); i++) {
            int authorNumber = i + 1;
            // creating anonymous class instances instead of the original Author class
            authors.add(new Author() {
                private String name = "Author";
                private String surname = "Anonymous";

                @Override
                public String getName() {
                    return this.name;
                }

                @Override
                public String getSurname() {
                    return surname;
                }

                @Override
                public void setSurname(String surname) {
                    this.surname = surname;
                }

                @Override
                public void setName(String name) {
                    if (name == null || name.isBlank()) {
                        throw new IllegalArgumentException("Author name can not be null or empty");
                    }
                    this.name = name;
                }

                @Override
                public String getFormattedNameSurname() {
                    return "Anonymous author #" + authorNumber;
                }

                @Override
                public String toString() {
                    return this.name + " " + this.surname;
                }

                @Override
                public boolean equals(Object o) {
                    if (o == null || getClass() != o.getClass()) return false;
                    Author author = (Author) o;
                    return Objects.equals(name, author.getName()) && Objects.equals(surname, author.getSurname());
                }

                @Override
                public int hashCode() {
                    return Objects.hash(name, surname);
                }
            });
        }

        books = new ArrayList<>();
        for (Author author : authors) {
            int bookCount = gen.getBoundedInt(1, 5);
            for (int i = 0; i < bookCount; i++) {
                String bookTitle = gen.getString(3, 15, true);
                books.add(new Book(bookTitle, author, gen.getBoundedInt(1, 3)));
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
                    // replaced an anonymous class with a lambda expression
                    LibraryItem newspaper = () -> "Library News, The Library Press";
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
