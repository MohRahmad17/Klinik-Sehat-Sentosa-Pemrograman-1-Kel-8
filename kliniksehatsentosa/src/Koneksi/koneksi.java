/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author rakag
 */
public class koneksi {
    private static Connection mysqlkonek;
    
    public static Connection koneksiDB() {
        if (mysqlkonek == null) {
            try {
                // URL database disesuaikan dengan nama database kamu
                String DB = "jdbc:mysql://localhost:3306/kliniksehatsentosa"; 
                String user = "root"; // Default user MySQL XAMPP
                String pass = "";     // Default password MySQL XAMPP (kosong)
                
                DriverManager.registerDriver(new com.mysql.jdbc.Driver());
                mysqlkonek = DriverManager.getConnection(DB, user, pass);
                
                // Opsional: aktifkan baris di bawah ini jika ingin mengetes koneksi berhasil saat aplikasi berjalan
                // JOptionPane.showMessageDialog(null, "Koneksi ke Database Berhasil!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}
