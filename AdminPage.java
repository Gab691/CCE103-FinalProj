package ShoppApp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AdminPage extends JFrame implements ActionListener {

    // menu bar initialization
    JMenuBar menuBar;
    Container con;
    JMenu menuSettings, menuProducts, menuUsers, menuReports;

    // File menu items
    JMenuItem itmNewTransaction, itmLogout, itmExit, itmViewProductsPage, itmViewUsersPage, itmViewReportsPage;

    //labels
    JLabel lblTitle, lblLogo;

    //buttons
    JButton btnViewProducts, btnViewUsers, btnViewReports;
    DefaultTableModel model;

    public AdminPage() {
        setTitle("Admin Panel");
        setBounds(0, 0, 1800, 900);
        setLocationRelativeTo(null);
        setResizable(false);

        menuBar = new JMenuBar();

        menuProducts = new JMenu("Products");
        menuUsers = new JMenu("Users");
        menuReports = new JMenu("Reports");
        menuSettings = new JMenu("Settings");

        //navigation
        itmViewProductsPage = new JMenuItem("View Products");
        itmViewUsersPage = new JMenuItem("View Users");
        itmViewReportsPage = new JMenuItem("View Reports");

        // File menu declaration
        itmNewTransaction = new JMenuItem("New Transaction");
        itmLogout = new JMenuItem("Logout");
        itmExit = new JMenuItem("Exit");

        con = getContentPane();
        con.setLayout(null);

        setJMenuBar(menuBar);
        menuBar.add(menuSettings);
        menuBar.add(menuProducts);
        menuBar.add(menuUsers);
        menuBar.add(menuReports);

        menuProducts.add(itmViewProductsPage);
        menuUsers.add(itmViewUsersPage);
        menuReports.add(itmViewReportsPage);

        menuSettings.add(itmNewTransaction);
        menuSettings.add(itmLogout);
        menuSettings.add(itmExit);

        ImageIcon icon = new ImageIcon(
            getClass().getResource("/ShoppApp/assets/Logo.png")
        );
        Image imgIcon = icon
            .getImage()
            .getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        setIconImage(imgIcon);

        //Title
        ImageIcon logo = new ImageIcon(
            getClass().getResource("/ShoppApp/assets/Logo.png")
        );
        Image img = logo
            .getImage()
            .getScaledInstance(140, 120, Image.SCALE_SMOOTH);
        ImageIcon resizedLogo = new ImageIcon(img);

        lblLogo = new JLabel(resizedLogo);
        lblLogo.setBounds(610, 300, 100, 100);
        con.add(lblLogo);

        lblTitle = new JLabel("Shop App");
        lblTitle.setFont(new Font("Roboto", Font.BOLD, 50));
        lblTitle.setBounds(720, 320, 300, 60);
        con.add(lblTitle);

        lblTitle = new JLabel("Admin");
        lblTitle.setFont(new Font("Roboto", Font.BOLD, 50));
        lblTitle.setBounds(990, 320, 300, 60);
        con.add(lblTitle);

        btnViewProducts = new JButton("View Products");
        btnViewProducts.setBounds(625, 420, 150, 35);
        btnViewProducts.setBackground(Color.BLACK);
        btnViewProducts.setForeground(Color.WHITE);
        con.add(btnViewProducts);

        btnViewUsers = new JButton("View Users");
        btnViewUsers.setBounds(820, 420, 150, 35);
        btnViewUsers.setBackground(Color.BLACK);
        btnViewUsers.setForeground(Color.WHITE);
        con.add(btnViewUsers);

        btnViewReports = new JButton("View Reports");
        btnViewReports.setBounds(1015, 420, 150, 35);
        btnViewReports.setBackground(Color.BLACK);
        btnViewReports.setForeground(Color.WHITE);
        con.add(btnViewReports);

        btnViewProducts.addActionListener(this);
        btnViewUsers.addActionListener(this);
        btnViewReports.addActionListener(this);
        itmExit.addActionListener(this);
        itmLogout.addActionListener(this);
        itmNewTransaction.addActionListener(this);
        itmViewProductsPage.addActionListener(this);
        itmViewUsersPage.addActionListener(this);
        itmViewReportsPage.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (
            e.getSource() == btnViewProducts ||
            e.getSource() == itmViewProductsPage
        ) {
            ProductsPage p = new ProductsPage();
            p.setVisible(true);
        } else if (e.getSource() == btnViewUsers) {
        } else if (e.getSource() == btnViewReports) {
        }
        //file menu
        else if (e.getSource() == itmLogout) {
            new LoginPage().setVisible(true);
            this.dispose();
        } else if (e.getSource() == itmExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        AdminPage ap = new AdminPage();
        ap.setVisible(true);
    }
}
