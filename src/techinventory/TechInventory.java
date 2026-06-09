/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package techinventory;

/**
 *
 * @author bryan
 */

import conexion.ConexionBD;
import java.sql.Connection;
import vistas.LoginForm;

public class TechInventory {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable(){
            public void run(){
                new LoginForm().setVisible(true);
            }
        });
    }
    
}
