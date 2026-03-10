package ShoppApp;

import ShoppApp.controller.DataStore;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CustomerShoppingPage extends JFrame implements ActionListener {

    Container con;
    DefaultListModel<String> productModel = new DefaultListModel<>();
    DefaultListModel<String> cartModel = new DefaultListModel<>();
    JList<String> productList = new JList<>(productModel);
    JList<String> cartList = new JList<>(cartModel);
    JTextField searchField = new JTextField(10);
    JTextField totalField = new JTextField(10);
    JLabel lblTitle, lblSearch;
    JButton btnAdd, btnCheckout, btnRemove, btnClear, btnRefresh;
    int totalAmount = 0;

    public CustomerShoppingPage() {
        setTitle("Shop App - Customer Page");
        setSize(1800, 900);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        con = getContentPane();
        con.setLayout(null);
        con.setBackground(Color.WHITE);

        loadProducts();

        // --- HEADER ---
        lblTitle = new JLabel("Shop App", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 60));
        lblTitle.setBounds(0, 40, 1800, 80);
        add(lblTitle);

        // --- LEFT COLUMN (Search & Product List) ---
        lblSearch = new JLabel("Search Product");
        lblSearch.setFont(new Font("Arial", Font.BOLD, 18));
        lblSearch.setBounds(100, 180, 150, 40);
        add(lblSearch);

        searchField.setBounds(260, 180, 300, 40);
        add(searchField);

        btnAdd = new JButton("Add to Cart");
        btnAdd.setBackground(new Color(33, 33, 33));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Arial", Font.BOLD, 16));
        btnAdd.setBounds(580, 180, 180, 40);
        add(btnAdd);

        JScrollPane productPane = new JScrollPane(productList);
        productList.setFont(new Font("Arial", Font.PLAIN, 18));
        productPane.setBounds(100, 240, 660, 550);
        add(productPane);

        // --- RIGHT COLUMN (My Cart & Actions) ---
        JLabel cartLabel = new JLabel("My Cart");
        cartLabel.setFont(new Font("Arial", Font.BOLD, 18));
        cartLabel.setBounds(850, 180, 100, 40);
        add(cartLabel);

        btnRemove = new JButton("Remove Cart");
        btnRemove.setBackground(new Color(200, 0, 0));
        btnRemove.setForeground(Color.WHITE);
        btnRemove.setBounds(1180, 180, 160, 40);
        add(btnRemove);

        btnClear = new JButton("Clear Cart");
        btnClear.setBackground(new Color(100, 149, 237));
        btnClear.setForeground(Color.WHITE);
        btnClear.setBounds(1350, 180, 160, 40);
        add(btnClear);

        JScrollPane cartPane = new JScrollPane(cartList);
        cartList.setFont(new Font("Roboto", Font.PLAIN, 18));
        cartPane.setBounds(850, 240, 660, 550);
        add(cartPane);

        // --- TOTAL & CHECKOUT ---
        JLabel totalLabel = new JLabel("Total");
        totalLabel.setFont(new Font("Roboto", Font.BOLD, 22));
        totalLabel.setBounds(1550, 240, 100, 40);
        add(totalLabel);

        totalField.setBounds(1550, 290, 180, 45);
        totalField.setFont(new Font("Roboto", Font.BOLD, 20));
        totalField.setText("₱ 0");
        totalField.setEditable(false);
        add(totalField);

        btnCheckout = new JButton("Checkout");
        btnCheckout.setBackground(new Color(106, 45, 214));
        btnCheckout.setForeground(Color.WHITE);
        btnCheckout.setFont(new Font("Roboto", Font.BOLD, 18));
        btnCheckout.setBounds(1550, 350, 180, 50);
        add(btnCheckout);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(580, 130, 180, 35);
        add(btnRefresh);

        btnRefresh.addActionListener(this);
    }

    private void loadProducts() {
        productModel.clear(); // Clear previous data

        for (int i = 0; i < DataStore.productModel.getRowCount(); i++) {
            String name = DataStore.productModel.getValueAt(i, 1).toString();
            String price = DataStore.productModel.getValueAt(i, 2).toString();

            productModel.addElement(name + " - ₱" + price);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        btnClear.addActionListener(this);
        btnCheckout.addActionListener(this);
        btnRemove.addActionListener(this);
        btnAdd.addActionListener(this);
        btnRefresh.addActionListener(this);

        if (e.getSource() == btnAdd) {
            String selected = productList.getSelectedValue();
            if (selected != null) {
                cartModel.addElement(selected);
                updateTotal(selected, true);
            }
        } else if (e.getSource() == btnClear) {
            cartModel.clear();
            totalAmount = 0;
            totalField.setText("₱ 0");
        } else if (e.getSource() == btnRemove) {
            String selected = cartList.getSelectedValue();
            if (selected != null) {
                cartModel.removeElement(selected);
                updateTotal(selected, false);
            }
        } else if (e.getSource() == btnCheckout) {
            totalAmount = 0;
            cartModel.clear();
            totalField.setText("₱ 0");
            JOptionPane.showMessageDialog(this, "Checkout successful!");
        } else if (e.getSource() == btnRefresh) {
            loadProducts();
        }
    }

    private void updateTotal(String item, boolean adding) {
        // Simple logic to extract numbers from the string
        String priceStr = item.replaceAll("[^0-9]", "");
        int price = Integer.parseInt(priceStr);
        totalAmount += adding ? price : -price;
        totalField.setText("₱ " + totalAmount);
    }

    public static void main(String[] args) {
        new CustomerShoppingPage().setVisible(true);
    }
}
