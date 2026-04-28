/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Zein
 */
public class koneksi {
     private static Connection koneksi;

    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
            String url = "jdbc:mysql://localhost:3306/db_perpustakaan";
            String user = "root";
            String pass = "";

            koneksi = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi berhasil");

        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        }
        return koneksi;
    }
}

