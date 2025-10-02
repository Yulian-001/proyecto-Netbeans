/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connectionDos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectionDos {
    static String url="jdbc:mysql://localhost:3306/usuarios1";
    static String user = "root";
    static String pass = "123456789";   
}

 public static Connection conectar(){
            
        Connection con = null;
        try {
            con=DriverManager.getConnection(url,user,pass);
            System.out.println("Conexion exitosa");
        }catch (SQLException e){
        
         e.printStackTrace();
        }
        
        return con;
    }
 