package ShoppApp;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ReportsPage extends JFrame {

    JMenuBar menubar;
    JMenu mnuFile, mnuProducts, mnuUsers, mnuReports;

    JLabel lblTitle, lblSales, lblTotal;
    JTextField txtTotal;
    JButton btnExport;
    JPanel reportBox;

    Container con;

    public ReportsPage() {
        con = getContentPane();
        setLayout(null);
        setVisible(true);
        setTitle("Reports Page");
        setBounds(0, 0, 1800, 900);
        setLocationRelativeTo(null);
        setResizable(true);


        NavMenu nav = new NavMenu(this);

        setJMenuBar(nav.menuBar);


        //  TITLE
        lblTitle = new JLabel("Shop App Admin");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));

        int frameWidth = 1200; // same as your frame width
        int labelWidth = 400; // estimated width of label
        int centerX = (frameWidth - labelWidth) / 2;

        con.add(lblTitle);
        lblTitle.setBounds(centerX, 40, labelWidth, 30);

        // SALES REPORT LABEL
        lblSales = new JLabel("Sales Report");
        lblSales.setFont(new Font("Arial", Font.PLAIN, 16));
        con.add(lblSales);
        lblSales.setBounds(100, 120, 200, 20);

        // REPORT BOX
        reportBox = new JPanel();
        reportBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        con.add(reportBox);
        reportBox.setBounds(100, 150, 650, 350);

        // TOTAL SALES
        lblTotal = new JLabel("Total Sales");
        con.add(lblTotal);
        lblTotal.setBounds(800, 200, 100, 20);

        txtTotal = new JTextField();
        con.add(txtTotal);
        txtTotal.setBounds(800, 230, 120, 25);

        // EXPORT BUTTON
        btnExport = new JButton("Export Report");
        btnExport.setBackground(new Color(0, 128, 0));
        btnExport.setForeground(Color.WHITE);
        con.add(btnExport);
        btnExport.setBounds(800, 270, 130, 30);
    }
}
