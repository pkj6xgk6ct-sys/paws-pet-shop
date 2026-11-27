/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThePawsShop;

/**
 *
 * @author Sithuruwan
 */
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

class ManagerPanel extends JPanel {
    private PawsShopSystem mainApp;

    public ManagerPanel(PawsShopSystem app) {
        mainApp = app;
        setLayout(new GridLayout(6, 1));

        JLabel titleLabel = new JLabel("Manager Dashboard", SwingConstants.CENTER);
        JLabel welcomeLabel = new JLabel("Welcome, " + mainApp.getLoggedInUser() + " (" + mainApp.getUserRole() + ")", SwingConstants.CENTER);
        
        add(titleLabel);
        add(welcomeLabel);

        JButton createCashierButton = new JButton("Create Cashier Account");
        JButton CashierDash = new JButton("Go to Cashier Dashboard");      
        JButton logoutButton = new JButton("Logout");

        createCashierButton.addActionListener(e -> createCashier());
        CashierDash.addActionListener(e -> loadcashierdashboard());
        
        logoutButton.addActionListener(e -> mainApp.switchToPanel(new LoginPanel(mainApp), "Login"));

        add(createCashierButton);
        add(CashierDash);
        
        
        add(logoutButton);
    }

    private void createCashier() {
        String username = JOptionPane.showInputDialog(this, "Enter Cashier Username:");
        String password = JOptionPane.showInputDialog(this, "Enter Cashier Password:");
        try {
            FileHandler.saveCashier(username, password);
            JOptionPane.showMessageDialog(this, "Cashier account created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void loadcashierdashboard(){
     DashboardF d1 = new DashboardF();
     d1.setVisible(true);
     
    }
}


 



