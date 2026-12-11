package com.library.ui;

import com.library.model.Book;
import com.library.model.LibraryItem;
import com.library.model.Magazine;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.time.Year;

public class ItemFormPanel extends JPanel {
    private final JComboBox<String> cmbType = new JComboBox<>(new String[]{"Book", "Magazine"});
    private final JTextField txtTitle = new JTextField(14);
    private final JTextField txtAuthorOrIssue = new JTextField(14);
    private final JTextField txtYear = new JTextField(7);
    private final JComboBox<String> cmbGenre = new JComboBox<>(new String[]{
            "Fiction", "Non-Fiction", "Sci-Fi", "History", "Programming", "Self-Help"
    });
    private final JTextField txtSearch = new JTextField(16);

    private final JLabel lblAuthorOrIssue = new JLabel("Author");
    private final JLabel lblGenre = new JLabel("Genre");
    private final JButton btnSearch = new JButton("Search");
    private final JButton btnClear = new JButton("Clear");

    public ItemFormPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        cmbType.addActionListener(e -> toggleTypeFields());

        JPanel fields = new JPanel(new GridLayout(2, 5, 8, 5));
        fields.add(new JLabel("Type"));
        fields.add(new JLabel("Title"));
        fields.add(lblAuthorOrIssue);
        fields.add(new JLabel("Year"));
        fields.add(lblGenre);

        fields.add(cmbType);
        fields.add(txtTitle);
        fields.add(txtAuthorOrIssue);
        fields.add(txtYear);
        fields.add(cmbGenre);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        searchRow.add(new JLabel("Search (Title or Author):"));
        searchRow.add(txtSearch);
        searchRow.add(btnSearch);
        searchRow.add(btnClear);

        add(fields, BorderLayout.CENTER);
        add(searchRow, BorderLayout.SOUTH);

        toggleTypeFields();
    }

    private void toggleTypeFields() {
        boolean bookSelected = "Book".equals(cmbType.getSelectedItem());
        lblAuthorOrIssue.setText(bookSelected ? "Author" : "Issue #");
        lblGenre.setVisible(bookSelected);
        cmbGenre.setVisible(bookSelected);
        revalidate();
        repaint();
    }

    public String getItemType() {
        return (String) cmbType.getSelectedItem();
    }

    public String getTitleInput() {
        String value = txtTitle.getText();
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        return value.trim();
    }

    public String getAuthorOrIssueInput() {
        String value = txtAuthorOrIssue.getText();
        String fieldName = "Book".equals(getItemType()) ? "Author" : "Issue number";
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public int getYearInput() {
        String raw = txtYear.getText();
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("Year cannot be empty.");
        }
        int year;
        try {
            year = Integer.parseInt(raw.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Year must be a whole number.");
        }
        int currentYear = Year.now().getValue();
        if (year < 1450 || year > currentYear) {
            throw new IllegalArgumentException("Year must be between 1450 and " + currentYear + ".");
        }
        return year;
    }

    public String getGenreInput() {
        return (String) cmbGenre.getSelectedItem();
    }

    public String getSearchText() {
        return txtSearch.getText();
    }

    public void onSearch(ActionListener listener) {
        btnSearch.addActionListener(listener);
    }

    public void onClear(ActionListener listener) {
        btnClear.addActionListener(listener);
    }

    public void loadItem(LibraryItem item) {
        if (item == null) {
            return;
        }
        txtTitle.setText(item.getTitle());
        txtYear.setText(String.valueOf(item.getYear()));
        if (item instanceof Book) {
            Book book = (Book) item;
            cmbType.setSelectedItem("Book");
            txtAuthorOrIssue.setText(book.getAuthor());
            cmbGenre.setSelectedItem(book.getGenre());
        } else if (item instanceof Magazine) {
            Magazine magazine = (Magazine) item;
            cmbType.setSelectedItem("Magazine");
            txtAuthorOrIssue.setText(magazine.getIssueNumber());
        }
        toggleTypeFields();
    }

    public void resetForm() {
        cmbType.setSelectedItem("Book");
        txtTitle.setText("");
        txtAuthorOrIssue.setText("");
        txtYear.setText("");
        cmbGenre.setSelectedIndex(0);
        toggleTypeFields();
    }

    public void resetSearch() {
        txtSearch.setText("");
    }
}

