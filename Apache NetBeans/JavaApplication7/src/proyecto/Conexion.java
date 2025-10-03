package proyecto;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Conexion {
    public static Connection getConexion() {
        try {
            // Conexión directa y simple
            String url = "jdbc:mysql://localhost:3306/clientes";
            Connection conn = DriverManager.getConnection(url, "root", "");
            
            System.out.println(" CONEXIÓN EXITOSA a BD 'exactos'");
            return conn;
            
        } catch (Exception e) {
            System.out.println("Error conexión BD: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                "Error conectando a BD:\n" + e.getMessage());
            return null;
        }
    }
}