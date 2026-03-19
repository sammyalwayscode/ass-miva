package model;

public class Magazine extends LibraryItem implements Borrowable {

    private boolean isBorrowed = false;

    public Magazine(String title, String author, int year) {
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
        return "Magazine";
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }
}