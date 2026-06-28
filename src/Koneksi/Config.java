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
 * @author Asus
 */
public class Config {
    private static Connection conn;
        public static Connection getConfig(){
            if (conn == null){
                try {
                    String url = "jdbc:mysql://localhost:3306/db_perternakan_231011401800";
                    String user = "root";
                    String password = "";
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection(url,user,password);
                    System.out.println("Koneksi ke Dtabase Berhasil");
                }catch (ClassNotFoundException | SQLException e) {
                    JOptionPane.showMessageDialog(null, "Koneksi Gagal: "+e.getMessage());
                    e.printStackTrace();
                }
            }
            return conn;
        }
        public static Connection getconfig(){
            throw new UnsupportedOperationException("Not supported yet.");
        }
}
