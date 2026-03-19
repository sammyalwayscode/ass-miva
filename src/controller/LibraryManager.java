package controller;

import model.*;
import java.util.*;

public class LibraryManager {

    public List<LibraryItem> items = new ArrayList<>();
    public Stack<LibraryItem> undoStack = new Stack<>();
    public Queue<String> reservationQueue = new LinkedList<>();

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void removeItem(LibraryItem item) {
        items.remove(item);
        undoStack.push(item);
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            items.add(undoStack.pop());
        }
    }

    public void reserve(String user) {
        reservationQueue.add(user);
    }
}