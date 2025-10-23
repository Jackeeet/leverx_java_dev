package com.pg.leverx.hw1;

import java.util.ArrayList;
import java.util.Objects;

public class Book implements LibraryItem {
    private String title;
    private Author author;
    private final ArrayList<BookCopy> physicalCopies;

    // this interface replaces the inner BookCopy class.
    public interface BookCopy {
        BookStatus getStatus();

        void setStatus(BookStatus status);

        String getBookCopyTitle();
    }

    // this interface replaces the static nested BookStatus class.
    public interface BookStatus {
        boolean isLoaned();

        void setLoaned(boolean isLoaned, String loanedUserId);

        String getLoanedUserId();
    }

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
        this.physicalCopies = new ArrayList<>();
    }

    public Book(String title, Author author, int numCopies) {
        this.title = title;
        this.author = author;
        this.physicalCopies = new ArrayList<>(numCopies);
        for (int i = 0; i < numCopies; i++) {
            int copyNumber = i + 1;
            // creating an anonymous class instance instead of using an inner class
            BookCopy copy = new BookCopy() {
                // using another anonymous class instance instead of using a static nested class
                BookStatus status = new BookStatus() {
                    boolean isLoaned = false;
                    String loanedUserId = null;

                    @Override
                    public boolean isLoaned() {
                        return this.isLoaned;
                    }

                    @Override
                    public void setLoaned(boolean isLoaned, String loanedUserId) {
                        this.isLoaned = isLoaned;
                        this.loanedUserId = loanedUserId;
                    }

                    @Override
                    public String getLoanedUserId() {
                        return this.loanedUserId;
                    }


                };
                final String bookCopyTitle = getFormattedTitleAndAuthor() + " (physical copy #" + copyNumber + ")";

                public BookStatus getStatus() {
                    return status;
                }

                public void setStatus(BookStatus status) {
                    this.status = status;
                }

                public String getBookCopyTitle() {
                    return bookCopyTitle;
                }
            };
            this.physicalCopies.add(copy);
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title can not be null or empty");
        }
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        if (author == null) {
            throw new IllegalArgumentException("Author can not be null");
        }
        this.author = author;
    }

    public String getFormattedTitleAndAuthor() {
        return "\"" + this.title + "\" by " + this.author.toString();
    }

    public String getFormattedTitleAuthorAndCopies() {
        return this.getFormattedTitleAndAuthor() + ", " + this.physicalCopies.size() + " copies";
    }

    @Override
    public String toString() {
        return this.title + " " + this.author.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author);
    }

    public ArrayList<BookCopy> getPhysicalCopies() {
        return physicalCopies;
    }

    public void addPhysicalCopy(BookCopy copy) {
        if (copy == null) {
            throw new IllegalArgumentException("copy can not be null");
        }
        this.physicalCopies.add(copy);
    }
}
