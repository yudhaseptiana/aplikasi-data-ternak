/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package apkpeternakan;
import view.formutama;

public class Apkpeternakan {

    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Perintah untuk memunculkan formutama ke layar
                formutama form = new formutama();
                form.setLocationRelativeTo(null);
                form.setVisible(true);
            }
        });
        
    }
    
}