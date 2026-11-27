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

class LoginPanel extends JPanel {
    private PawsShopSystem mainApp;

    public LoginPanel(PawsShopSystem app) {
        mainApp = app;
        setLayout(new GridLayout(4, 1));

        JLabel titleLabel = new JLabel("Paws Shop Login", SwingConstants.CENTER);
        add(titleLabel);

        JButton managerLoginButton = new JButton("Login as Manager");
        JButton cashierLoginButton = new JButton("Login as Cashier");

        managerLoginButton.addActionListener(e -> login("Manager"));
        cashierLoginButton.addActionListener(e -> login("Cashier"));

        add(managerLoginButton);
        add(cashierLoginButton);
    }

    private void login(String role) {
        String username = JOptionPane.showInputDialog(this, "Enter Username:");
        String password = JOptionPane.showInputDialog(this, "Enter Password:");

        if (role.equals("Manager") && username.equals("admin") && password.equals("admin")) {
            mainApp.setLoggedInUser(username, role);
            ManagerPanel managerPanel = new ManagerPanel(mainApp);
            mainApp.switchToPanel(managerPanel, "ManagerPanel");
        } else if (role.equals("Cashier")) {
            try {
                if (FileHandler.verifyCashier(username, password)) {
                    mainApp.setLoggedInUser(username, role);
                    DashboardF cashierPanel = new DashboardF();
                    cashierPanel.setVisible(true);
                    
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Cashier credentials.");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Manager credentials.");
        }
    }
}
