package model;

public class Journal extends LibraryItem implements Borrowable {

    private boolean isBorrowed = false;

    public Journal(String title, String author, int year) {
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
        return "Journal";
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }
}