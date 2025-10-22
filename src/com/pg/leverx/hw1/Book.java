package com.pg.leverx.hw1;

import java.util.ArrayList;
import java.util.Objects;

public class Book implements LibraryItem {
    private String title;
    private Author author;
    private final ArrayList<BookCopy> physicalCopies;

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
            this.physicalCopies.add(new BookCopy(i + 1));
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

    // this nested class accesses Book's instance method getFormattedTitleAndAuthor,
    // so it's not static
    public class BookCopy {
        private BookStatus status;
        private final String bookCopyTitle;

        public BookCopy() {
            this.bookCopyTitle = getFormattedTitleAndAuthor() + " (physical copy)";
            this.status = new BookStatus();
        }

        public BookCopy(int copyNumber) {
            this.bookCopyTitle = getFormattedTitleAndAuthor() + " (physical copy #" + copyNumber + ")";
            this.status = new BookStatus();
        }

        public BookStatus getStatus() {
            return status;
        }

        public void setStatus(BookStatus status) {
            this.status = status;
        }

        public String getBookCopyTitle() {
            return bookCopyTitle;
        }
    }

    // this nested class does not access Book's private fields/methods, so it is static
    public static class BookStatus {
        private boolean isLoaned;
        private String loanedUserId;

        public BookStatus() {
        }

        public BookStatus(boolean isLoaned, String loanedUserId) {
            this.setLoaned(isLoaned, loanedUserId);
        }

        public boolean isLoaned() {
            return this.isLoaned;
        }

        public void setLoaned(boolean isLoaned, String loanedUserId) {
            this.isLoaned = isLoaned;
            this.loanedUserId = loanedUserId;
        }

        public String getLoanedUserId() {
            return loanedUserId;
        }
    }
}
