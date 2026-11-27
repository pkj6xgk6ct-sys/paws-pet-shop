/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThePawsShop;

/**
 *
 * @author Sithuruwan
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class PawsShopSystem extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String loggedInUser;
    private String userRole;

    public PawsShopSystem() {
        setTitle("Paws Shop System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add Login Screen
        LoginPanel loginPanel = new LoginPanel(this);
        mainPanel.add(loginPanel, "Login");

        add(mainPanel);
        cardLayout.show(mainPanel, "Login");
    }

    public void setLoggedInUser(String username, String role) {
        this.loggedInUser = username;
        this.userRole = role;
    }

    public String getLoggedInUser() {
        return loggedInUser;
    }

    public String getUserRole() {
        return userRole;
    }

    public void switchToPanel(JPanel panel, String panelName) {
        mainPanel.add(panel, panelName);
        cardLayout.show(mainPanel, panelName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PawsShopSystem app = new PawsShopSystem();
            app.setVisible(true);
        });
    }
}
