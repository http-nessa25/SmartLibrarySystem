package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import controller.LibraryManager;
import model.Book;
import model.UserAccount;

import controller.BorrowController;
import model.LibraryItem;
import controller.SearchEngine;


public class MainWindow extends JFrame {

    private DefaultTableModel tableModel;
    private DefaultTableModel userTableModel;

    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JTextField categoryField;
    private JTextField isbnField;

    private JTextField userIdField;
    private JTextField userNameField;
    private JTextField userEmailField;

private BorrowController borrowController = new BorrowController();
private SearchEngine searchEngine = new SearchEngine();
    private LibraryManager manager = new LibraryManager();

    public MainWindow() {

        setTitle("Smart Library Circulation & Automation System");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createMenuBar();
        createTabs();

        setVisible(true);
    }

    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createTabs() {

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Books", createBooksPanel());
        tabs.addTab("Users", createUsersPanel());
       tabs.addTab("Borrow / Return", createBorrowPanel());
        tabs.addTab("Search", createSearchPanel());
        tabs.addTab("Reports", createReportsPanel());
        add(tabs);
    }

    private JPanel createBooksPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        idField = new JTextField();
        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();
        categoryField = new JTextField();
        isbnField = new JTextField();

        formPanel.add(new JLabel("Book ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);

        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        formPanel.add(new JLabel("ISBN:"));
        formPanel.add(isbnField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton addBookButton = new JButton("Add Book");

        buttonPanel.add(addBookButton);

        String[] columns = {
                "ID",
                "Title",
                "Author",
                "Year",
                "Category",
                "Available"
        };

        tableModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        addBookButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                Book book = new Book(
                        idField.getText(),
                        titleField.getText(),
                        authorField.getText(),
                        Integer.parseInt(yearField.getText()),
                        categoryField.getText(),
                        isbnField.getText());

                manager.addLibraryItem(book);

                tableModel.addRow(new Object[]{
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getYear(),
                        book.getCategory(),
                        "Yes"
                });

                idField.setText("");
                titleField.setText("");
                authorField.setText("");
                yearField.setText("");
                categoryField.setText("");
                isbnField.setText("");
            }
        });

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createUsersPanel() {

        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        JPanel formPanel = new JPanel(new GridLayout(3,2,10,10));

        userIdField = new JTextField();
        userNameField = new JTextField();
        userEmailField = new JTextField();

        formPanel.add(new JLabel("User ID:"));
        formPanel.add(userIdField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(userNameField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(userEmailField);

        JButton addUserButton = new JButton("Add User");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addUserButton);

        String[] userColumns = {
                "User ID",
                "Name",
                "Email"
        };

        userTableModel = new DefaultTableModel(userColumns,0);

        JTable userTable = new JTable(userTableModel);

        JScrollPane scrollPane = new JScrollPane(userTable);

        addUserButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                UserAccount user = new UserAccount(
                        userIdField.getText(),
                        userNameField.getText(),
                        userEmailField.getText());

                manager.addUser(user);

                userTableModel.addRow(new Object[]{
                        user.getUserId(),
                        user.getName(),
                        user.getEmail()
                });

                userIdField.setText("");
                userNameField.setText("");
                userEmailField.setText("");
            }

        });

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(formPanel,BorderLayout.CENTER);
        topPanel.add(buttonPanel,BorderLayout.SOUTH);

        panel.add(topPanel,BorderLayout.NORTH);
        panel.add(scrollPane,BorderLayout.CENTER);

        return panel;
    }
private JPanel createBorrowPanel() {

    JPanel panel = new JPanel(new BorderLayout(10,10));
    panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    JPanel form = new JPanel(new GridLayout(2,2,10,10));

    JTextField bookIdField = new JTextField();
    JTextField userIdBorrowField = new JTextField();

    form.add(new JLabel("Book ID:"));
    form.add(bookIdField);

    form.add(new JLabel("User ID:"));
    form.add(userIdBorrowField);

    JButton borrowButton = new JButton("Borrow Book");
    JButton returnButton = new JButton("Return Book");

    JPanel buttons = new JPanel();

    buttons.add(borrowButton);
    buttons.add(returnButton);

    JTextField statusField = new JTextField();
    statusField.setEditable(false);

    borrowButton.addActionListener(e -> {

    LibraryItem item = manager.findBookById(bookIdField.getText());

    UserAccount user = manager.findUserById(userIdBorrowField.getText());

    if (item == null) {

        statusField.setText("Book not found.");

        return;

    }

    if (user == null) {

        statusField.setText("User not found.");

        return;

    }

    borrowController.borrowBook((Book)item, user);

    statusField.setText("Book borrowed successfully.");

});
    returnButton.addActionListener(e -> {

    LibraryItem item = manager.findBookById(bookIdField.getText());

    UserAccount user = manager.findUserById(userIdBorrowField.getText());

    if (item == null || user == null) {

        statusField.setText("Book or User not found.");

        return;

    }

    borrowController.returnBook((Book)item, user);

    statusField.setText("Book returned successfully.");

});

    panel.add(form, BorderLayout.NORTH);
    panel.add(buttons, BorderLayout.CENTER);
    panel.add(statusField, BorderLayout.SOUTH);

    return panel;
}
private JPanel createSearchPanel() {

    JPanel panel = new JPanel(new BorderLayout(10,10));
    panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    JPanel top = new JPanel(new GridLayout(3,2,10,10));

    JTextField titleField = new JTextField();

    String[] methods = {
            "Linear Search",
            "Binary Search",
            "Recursive Search"
    };

    javax.swing.JComboBox<String> methodBox =
            new javax.swing.JComboBox<>(methods);

    JButton searchButton = new JButton("Search");

    JTextArea resultArea = new JTextArea();
    resultArea.setEditable(false);

    top.add(new JLabel("Book Title"));
    top.add(titleField);

    top.add(new JLabel("Method"));
    top.add(methodBox);

    top.add(new JLabel(""));
    top.add(searchButton);

    searchButton.addActionListener(e -> {

        String title = titleField.getText();

        LibraryItem result = null;

        switch(methodBox.getSelectedIndex()) {

            case 0:
                result = searchEngine.linearSearch(
                        manager.getDatabase().getLibraryItems(),
                        title);
                break;

            case 1:
                searchEngine.selectionSortByTitle(
                        manager.getDatabase().getLibraryItems());

                result = searchEngine.binarySearch(
                        manager.getDatabase().getLibraryItems(),
                        title);
                break;

            case 2:
                result = searchEngine.recursiveSearch(
                        manager.getDatabase().getLibraryItems(),
                        title,
                        0);
                break;
        }

        if(result == null) {

            resultArea.setText("Book not found.");

        } else {

            resultArea.setText(
                    "ID: " + result.getId()
                    + "\nTitle: " + result.getTitle()
                    + "\nAuthor: " + result.getAuthor()
                    + "\nYear: " + result.getYear()
                    + "\nCategory: " + result.getCategory());

        }

    });

    panel.add(top, BorderLayout.NORTH);
    panel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

    return panel;

}
private JPanel createReportsPanel() {

    JPanel panel = new JPanel(new BorderLayout());

    JTextArea reportArea = new JTextArea();
    reportArea.setEditable(false);

    JButton generateButton = new JButton("Generate Report");

    generateButton.addActionListener(e -> {

        int books = manager.getDatabase().getLibraryItems().size();
        int users = manager.getDatabase().getUsers().size();

        reportArea.setText(
                "SMART LIBRARY REPORT\n\n" +
                "Total Books: " + books +
                "\nTotal Users: " + users +
                "\n\nReport generated successfully."
        );

    });

    panel.add(generateButton, BorderLayout.NORTH);
    panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

    return panel;
}

}