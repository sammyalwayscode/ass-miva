package model;

public class Book extends LibraryItem implements Borrowable {

    private boolean isBorrowed = false;

    public Book(String title, String author, int year) {
        super(title, author, year);
    }

    @Override
    public void borrow() {
        isBorrowed = true;
    }

    @Override
    public void returnItem() {
        isBorrowed = false;
    }

    @Override
    public String getType() {
        return "Book";
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }
}