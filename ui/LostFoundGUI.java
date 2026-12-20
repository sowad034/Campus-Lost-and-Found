package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.LostItem;
import service.LostFoundService;

public class LostFoundGUI extends JFrame {
    private JTextField txtId;
    private JTextField txtItemName;
    private JComboBox<String> cmbCategory;
    private JTextField txtLocation;
    private JTextField txtContact;
    private JComboBox<String> cmbStatus;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JLabel lblTotal;
    private JLabel lblLost;
    private JLabel lblFound;

    private JTable itemTable;
    private DefaultTableModel tableModel;
    private LostFoundService service;

    private Color forestHeader = new Color(17, 75, 65);
    private Color pageBg = new Color(245, 247, 246);
    private Color cardBorder = new Color(213, 224, 220);
    private Color emeraldBtn = new Color(16, 122, 102);
    private Color blueBtn = new Color(37, 99, 235);
    private Color crimsonBtn = new Color(210, 45, 55);
    private Color amberBtn = new Color(210, 125, 15);
    private Color grayBtn = new Color(95, 110, 118);

    public LostFoundGUI() {
        service = new LostFoundService();

        setTitle("Campus Lost & Found Management System");
        setSize(1120, 670);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(14, 14));
        mainPanel.setBackground(pageBg);
        mainPanel.setBorder(new EmptyBorder(0, 0, 16, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(forestHeader);
        headerPanel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel heading = new JLabel("CAMPUS LOST & FOUND SYSTEM");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);

        JLabel subHeading = new JLabel("University Campus Item Reporting & Recovery Desk");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subHeading.setForeground(new Color(195, 228, 220));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 2));
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subHeading);
        headerPanel.add(titlePanel, BorderLayout.WEST);

        JPanel badgePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 4));
        badgePanel.setOpaque(false);
        lblTotal = createBadge("Total: 0", new Color(32, 102, 90));
        lblLost = createBadge("Lost: 0", crimsonBtn);
        lblFound = createBadge("Found: 0", amberBtn);
        badgePanel.add(lblTotal);
        badgePanel.add(lblLost);
        badgePanel.add(lblFound);
        headerPanel.add(badgePanel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 12));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(cardBorder, 1),
            new EmptyBorder(18, 20, 18, 20)
        ));
        formCard.setPreferredSize(new Dimension(380, 0));

        JLabel formTitle = new JLabel("Item Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formTitle.setForeground(forestHeader);
        formCard.add(formTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 16));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        txtId = createTextField();
        txtItemName = createTextField();
        cmbCategory = new JComboBox<>(new String[]{"Electronics", "ID / Document", "Personal", "Stationery", "Bag / Wallet", "Other"});
        styleComboBox(cmbCategory);
        txtLocation = createTextField();
        txtContact = createTextField();
        cmbStatus = new JComboBox<>(new String[]{"Lost", "Found", "Claimed"});
        styleComboBox(cmbStatus);

        formPanel.add(createLabel("Item ID:"));
        formPanel.add(txtId);
        formPanel.add(createLabel("Item Name:"));
        formPanel.add(txtItemName);
        formPanel.add(createLabel("Category:"));
        formPanel.add(cmbCategory);
        formPanel.add(createLabel("Campus Location:"));
        formPanel.add(txtLocation);
        formPanel.add(createLabel("Contact Info:"));
        formPanel.add(txtContact);
        formPanel.add(createLabel("Status:"));
        formPanel.add(cmbStatus);

        formCard.add(formPanel, BorderLayout.CENTER);

        JPanel tableCard = new JPanel(new BorderLayout(0, 10));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(cardBorder, 1),
            new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel tableTitle = new JLabel("Reported Items");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tableTitle.setForeground(forestHeader);
        tableCard.add(tableTitle, BorderLayout.NORTH);

        String[] columns = {"Item ID", "Item Name", "Category", "Location", "Contact", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        itemTable = new JTable(tableModel);
        itemTable.setRowHeight(32);
        itemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemTable.setGridColor(new Color(230, 237, 234));
        itemTable.setSelectionBackground(new Color(209, 250, 229));
        itemTable.setSelectionForeground(forestHeader);
        itemTable.setShowVerticalLines(false);
        itemTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        itemTable.getTableHeader().setBackground(new Color(236, 244, 241));
        itemTable.getTableHeader().setForeground(forestHeader);
        itemTable.getTableHeader().setPreferredSize(new Dimension(0, 36));

        itemTable.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("Segoe UI", Font.BOLD, 12));
                String status = value == null ? "" : value.toString();
                if (!isSelected) {
                    if ("Lost".equalsIgnoreCase(status)) {
                        setForeground(new Color(185, 28, 28));
                    } else if ("Found".equalsIgnoreCase(status)) {
                        setForeground(new Color(180, 83, 9));
                    } else {
                        setForeground(new Color(21, 128, 61));
                    }
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 251, 250));
                }
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(itemTable);
        scrollPane.setBorder(new LineBorder(cardBorder, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(16, 0));
        centerPanel.setBackground(pageBg);
        centerPanel.setBorder(new EmptyBorder(0, 20, 0, 20));
        centerPanel.add(formCard, BorderLayout.WEST);
        centerPanel.add(tableCard, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 12, 0));
        buttonPanel.setBackground(pageBg);
        buttonPanel.setBorder(new EmptyBorder(0, 20, 0, 20));

        btnAdd = createButton("Add Item", emeraldBtn);
        btnUpdate = createButton("Update", blueBtn);
        btnDelete = createButton("Delete", crimsonBtn);
        btnSearch = createButton("Search", amberBtn);
        btnClear = createButton("Clear", grayBtn);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        btnAdd.addActionListener(e -> addItem());
        btnUpdate.addActionListener(e -> updateItem());
        btnDelete.addActionListener(e -> deleteItem());
        btnSearch.addActionListener(e -> searchItem());
        btnClear.addActionListener(e -> clearFields());

        itemTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedItem();
            }
        });

        refreshTable();
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(45, 62, 58));
        return lbl;
    }

    private JLabel createBadge(String text, Color bg) {
        JLabel lbl = new JLabel(text);
        lbl.setOpaque(true);
        lbl.setBackground(bg);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setBorder(new EmptyBorder(6, 12, 6, 12));
        return lbl;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(cardBorder, 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(0, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addItem() {
        if (!validateFields()) {
            return;
        }
        String id = txtId.getText().trim();
        String name = txtItemName.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        String location = txtLocation.getText().trim();
        String contact = txtContact.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();

        LostItem item = new LostItem(id, name, category, location, contact, status);
        if (service.addItem(item)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item reported successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Item ID already exists!");
        }
    }

    private void searchItem() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Item ID.");
            return;
        }
        LostItem item = service.searchItem(id);
        if (item != null) {
            txtItemName.setText(item.getItemName());
            cmbCategory.setSelectedItem(item.getCategory());
            txtLocation.setText(item.getLocation());
            txtContact.setText(item.getContactInfo());
            cmbStatus.setSelectedItem(item.getStatus());
            JOptionPane.showMessageDialog(this, "Item found successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Item not found!");
        }
    }

    private void updateItem() {
        if (!validateFields()) {
            return;
        }
        String id = txtId.getText().trim();
        String name = txtItemName.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        String location = txtLocation.getText().trim();
        String contact = txtContact.getText().trim();
        String status = (String) cmbStatus.getSelectedItem();

        if (service.updateItem(id, name, category, location, contact, status)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Item not found!");
        }
    }

    private void deleteItem() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Item ID.");
            return;
        }
        if (service.searchItem(id) == null) {
            JOptionPane.showMessageDialog(this, "Item not found!");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this item?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            service.deleteItem(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Item deleted successfully!");
            clearFields();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtItemName.setText("");
        cmbCategory.setSelectedIndex(0);
        txtLocation.setText("");
        txtContact.setText("");
        cmbStatus.setSelectedIndex(0);
        itemTable.clearSelection();
    }

    private boolean validateFields() {
        String id = txtId.getText().trim();
        String name = txtItemName.getText().trim();
        String location = txtLocation.getText().trim();
        String contact = txtContact.getText().trim();

        if (id.isEmpty() || name.isEmpty() || location.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }
        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (LostItem item : service.getAllItems()) {
            Object[] row = {
                item.getItemId(),
                item.getItemName(),
                item.getCategory(),
                item.getLocation(),
                item.getContactInfo(),
                item.getStatus()
            };
            tableModel.addRow(row);
        }
        lblTotal.setText("Total: " + service.getAllItems().size());
        lblLost.setText("Lost: " + service.countByStatus("Lost"));
        lblFound.setText("Found: " + service.countByStatus("Found"));
    }

    private void loadSelectedItem() {
        int selectedRow = itemTable.getSelectedRow();
        if (selectedRow >= 0) {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtItemName.setText(tableModel.getValueAt(selectedRow, 1).toString());
            cmbCategory.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
            txtLocation.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtContact.setText(tableModel.getValueAt(selectedRow, 4).toString());
            cmbStatus.setSelectedItem(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }
}
