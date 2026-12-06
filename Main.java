import javax.swing.*;
import javax.swing.table.*;

import com.inventory.inventorymanagement.Product;

import java.awt.*;
import java.util.ArrayList;

public class Main {

    static ArrayList<Product> products = new ArrayList<>();

    static JFrame frame;
    static DefaultTableModel model;
    static JTable table;
    static JLabel totalProducts, totalStock, totalValue;
    static CardLayout cardLayout;
    static JPanel pages;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createUI);
    }

    static void createUI() {

        frame = new JFrame("Inventory Management System");
        frame.setSize(1100, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(30, 35, 45));
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  INVENTORY");
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(35, 15, 40, 10));

        JButton dashboardBtn = createSidebarButton("Dashboard");
        JButton productsBtn = createSidebarButton("Products");

        sidebar.add(logo);
        sidebar.add(dashboardBtn);
        sidebar.add(productsBtn);

        // PAGE SYSTEM
        cardLayout = new CardLayout();
        pages = new JPanel(cardLayout);
        pages.setBackground(new Color(245, 247, 250));

        JPanel dashboardPage = createDashboard();
        JPanel productsPage = createProductsPage();

        pages.add(dashboardPage, "Dashboard");
        pages.add(productsPage, "Products");

        dashboardBtn.addActionListener(e ->
                cardLayout.show(pages, "Dashboard"));

        productsBtn.addActionListener(e ->
                cardLayout.show(pages, "Products"));

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(pages, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    // DASHBOARD PAGE
    static JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Inventory Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 30));

        totalProducts = new JLabel("0");
        totalStock = new JLabel("0");
        totalValue = new JLabel("Rs. 0");

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);

        cards.add(createCard("Total Products", totalProducts));
        cards.add(createCard("Total Stock", totalStock));
        cards.add(createCard("Inventory Value", totalValue));

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setOpaque(false);

        content.add(title, BorderLayout.NORTH);
        content.add(cards, BorderLayout.CENTER);

        JLabel info = new JLabel(
                "Use the Products section to add and search inventory.",
                SwingConstants.CENTER);

        info.setFont(new Font("Arial", Font.PLAIN, 16));
        info.setForeground(Color.GRAY);

        content.add(info, BorderLayout.SOUTH);

        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    // PRODUCTS PAGE
    static JPanel createProductsPage() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Products");
        title.setFont(new Font("Arial", Font.BOLD, 30));

        JButton addButton = new JButton("+ Add Product");
        addButton.setBackground(new Color(50, 110, 220));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        header.add(title, BorderLayout.WEST);
        header.add(addButton, BorderLayout.EAST);

        // SEARCH
        JTextField searchField = new JTextField(20);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setOpaque(false);

        searchPanel.add(new JLabel("Search: "));
        searchPanel.add(searchField);

        // TABLE
        String[] columns = {"Product ID", "Product Name", "Price", "Quantity"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));

        table.getTableHeader().setBackground(
                new Color(230, 235, 242));

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel tableTitle = new JLabel("Product List");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 20));

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // SEARCH FILTER
        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            void filter() {
                String text = searchField.getText();

                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(
                        RowFilter.regexFilter(
                            "(?i)" +
                            java.util.regex.Pattern.quote(text)
                        )
                    );
                }
            }
        });

        addButton.addActionListener(e -> addProduct());

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setOpaque(false);

        content.add(searchPanel, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        panel.add(header, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        return panel;
    }

    // SIDEBAR BUTTON
    static JButton createSidebarButton(String text) {

        JButton button = new JButton("   " + text);

        button.setForeground(Color.WHITE);
        button.setBackground(new Color(30, 35, 45));
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(220, 50));

        return button;
    }

    // STATISTICS CARD
    static JPanel createCard(String heading, JLabel value) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel headingLabel = new JLabel(heading);
        headingLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        headingLabel.setForeground(Color.GRAY);

        value.setFont(new Font("Arial", Font.BOLD, 28));
        value.setForeground(new Color(30, 35, 45));

        card.add(headingLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(value);

        return card;
    }

    // ADD PRODUCT
    static void addProduct() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        Object[] fields = {
            "Product ID:", idField,
            "Product Name:", nameField,
            "Price:", priceField,
            "Quantity:", quantityField
        };

        int result = JOptionPane.showConfirmDialog(
                frame,
                fields,
                "Add New Product",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {

                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int quantity = Integer.parseInt(quantityField.getText().trim());

                if (name.isEmpty() || price < 0 || quantity < 0) {
                    JOptionPane.showMessageDialog(
                            frame, "Enter valid product details.");
                    return;
                }

                // CHECK DUPLICATE ID
                for (Product p : products) {
                    if (p.id == id) {
                        JOptionPane.showMessageDialog(
                                frame, "Product ID already exists!");
                        return;
                    }
                }

                // CREATE PRODUCT
                Product p = new Product(id, name, price, quantity);

                products.add(p);

                model.addRow(new Object[]{
                    p.id, p.name, p.price, p.quantity
                });

                updateStats();

                JOptionPane.showMessageDialog(
                        frame, "Product added successfully!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        frame, "Please enter valid numerical values.");
            }
        }
    }

    // UPDATE DASHBOARD
    static void updateStats() {

        int stock = 0;
        double value = 0;

        for (Product p : products) {

            stock += p.quantity;
            value += p.price * p.quantity;
        }

        totalProducts.setText(String.valueOf(products.size()));
        totalStock.setText(String.valueOf(stock));

        totalValue.setText(
                String.format("Rs. %.2f", value));
    }
}