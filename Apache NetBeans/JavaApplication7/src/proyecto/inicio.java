package proyecto;

import java.sql.Connection;

public class inicio {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA FINAL ===");
        
        boolean conexionExitosa = false;
        
        try {
            // Probar driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println(" Driver cargado correctamente");
            
            // Probar conexión
            Connection conn = Conexion.getConexion();
            if (conn != null) {
                System.out.println(" Conexión a BD exitosa");
                conn.close();
                conexionExitosa = true;
            } else {
                System.out.println(" Conexión falló");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // EJECUTAR APLICACIÓN BASADO EN RESULTADO
        
        if (conexionExitosa) {
            System.out.println("=== MODO CON BASE DE DATOS ===");
            ejecutarAppNormal();
        } else {
            System.out.println("=== MODO SIN BASE DE DATOS ===");
            mostrarMensajeYSalir();
        }
    }
    
    private static void ejecutarAppNormal() {
        java.awt.EventQueue.invokeLater(() -> {
            new formproductosNuevo().setVisible(true);
        });
    }
    
    private static void mostrarMensajeYSalir() {
        javax.swing.JOptionPane.showMessageDialog(null,
            "NO SE PUDO CONECTAR A LA BASE DE DATOS\n\n" +
            "Problema: Driver MySQL no funciona correctamente\n\n" +
            "Solución necesaria:\n" +
            "1. Verificar que el conector JAR sea válido\n" +
            "2. Revisar configuración de Conexion.java\n" +
            "3. Verificar que la BD 'exactos' exista\n\n" +
            "La aplicación no puede continuar sin conexión a BD.");
        
        System.exit(0);
        // Cerrar aplicación
    }
}