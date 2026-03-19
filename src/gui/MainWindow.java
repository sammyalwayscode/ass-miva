package gui;

import javax.swing.*;
import java.awt.*;
import controller.*;
import model.*;

public class MainWindow {

    private LibraryManager manager = new LibraryManager();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public MainWindow() {

        JFrame frame = new JFrame("Smart Library System");
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());

        // List
        JList<String> itemList = new JList<>(listModel);
        frame.add(new JScrollPane(itemList), BorderLayout.CENTER);

        // Top Panel
        JPanel topPanel = new JPanel();
        JTextField titleField = new JTextField(10);
        JButton addBtn = new JButton("Add");
        JButton searchBtn = new JButton("Search");

        topPanel.add(titleField);
        topPanel.add(addBtn);
        topPanel.add(searchBtn);

        frame.add(topPanel, BorderLayout.NORTH);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        JButton sortBtn = new JButton("Sort");
        JButton undoBtn = new JButton("Undo");
        JButton deleteBtn = new JButton("Delete");
        bottomPanel.add(deleteBtn);

        bottomPanel.add(sortBtn);
        bottomPanel.add(undoBtn);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // EVENTS

        addBtn.addActionListener(e -> {
            String title = titleField.getText();
            Book book = new Book(title, "Author", 2024);
            manager.addItem(book);
            listModel.addElement(title);
        });



        searchBtn.addActionListener(e -> {
            String title = titleField.getText();
            LibraryItem item = SearchEngine.linearSearch(manager.items, title);

            JOptionPane.showMessageDialog(frame,
                    item != null ? "Found!" : "Not Found");
        });

        deleteBtn.addActionListener(e -> {
            int selectedIndex = itemList.getSelectedIndex();

            if (selectedIndex != -1) {
                LibraryItem item = manager.items.get(selectedIndex);

                manager.removeItem(item); // pushes to stack
                listModel.remove(selectedIndex);

                JOptionPane.showMessageDialog(frame, "Item Deleted!");
            } else {
                JOptionPane.showMessageDialog(frame, "Select an item first!");
            }
        });

//        sortBtn.addActionListener(e -> {
//            SearchEngine.insertionSort(manager.items);
//            JOptionPane.showMessageDialog(frame, "Sorted!");
//        });
        sortBtn.addActionListener(e -> {
            SearchEngine.insertionSort(manager.items);
            // Refresh UI list
            listModel.clear();
            for (LibraryItem item : manager.items) {
                listModel.addElement(item.getTitle());
            }

            JOptionPane.showMessageDialog(frame, "Sorted!");
        });

        undoBtn.addActionListener(e -> {
            manager.undo();
            // Refresh UI list
            listModel.clear();
            for (LibraryItem item : manager.items) {
                listModel.addElement(item.getTitle());
            }
            JOptionPane.showMessageDialog(frame, "Undo Done!");
        });



        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}