package proyecto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ProductoDAO {
    
    public void cargarDatosEnTabla(JTable tabla) {
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM clientes")) {
            
            DefaultTableModel model = (DefaultTableModel) tabla.getModel();
            model.setRowCount(0);
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),      
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("producto")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage());
        }
    }
    
    public void insertarProducto(String nombre, String direccion, String telefono, String producto) {
        String sql = "INSERT INTO clientes (nombre, direccion, telefono, producto) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre);
            pstmt.setString(2, direccion);
            pstmt.setString(3, telefono);
            pstmt.setString(4, producto);
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente guardado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }
    
    public void actualizarProducto(int id, String nombre, String direccion, String telefono, String producto) {
        String sql = "UPDATE clientes SET nombre=?, direccion=?, telefono=?, producto=? WHERE id=?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nombre);
            pstmt.setString(2, direccion);
            pstmt.setString(3, telefono);
            pstmt.setString(4, producto);
            pstmt.setInt(5, id);
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente modificado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + e.getMessage());
        }
    }
    
    public void eliminarProducto(int id) {
        String sql = "DELETE FROM clientes WHERE id=?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}