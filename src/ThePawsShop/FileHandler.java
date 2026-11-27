/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThePawsShop;

/**
 *
 * @author Sithuruwan
 */
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static void saveCashier(String username, String password) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("cashiers.txt", true));
        writer.write(username + "," + password);
        writer.newLine();
        writer.close();
    }

    public static boolean verifyCashier(String username, String password) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("cashiers.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts[0].equals(username) && parts[1].equals(password)) {
                reader.close();
                return true;
            }
        }
        reader.close();
        return false;
    }
}

    

    
