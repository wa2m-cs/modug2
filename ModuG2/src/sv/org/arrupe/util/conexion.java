/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.util;
import java.sql.*;


public class conexion {

    private Connection conexion = null;
    private Statement s = null;
    private ResultSet rs = null;
    private String ingresoempleados = "";

    // Constructor
    public conexion() throws SQLException {
        try {

            Class.forName("com.mysql.jdbc.Driver");

            conexion = DriverManager.getConnection("jdbc:mysql://localhost/modug2", "root", "");

            s = conexion.createStatement();

            System.out.println("Conexion Exitosa");

        } catch (ClassNotFoundException e1) {
            System.out.println("ERROR:No encuentro el driver de la BD: " + e1.getMessage());
        }
    }
public void setRs(String sql) {
    try {
        this.rs = s.executeQuery(sql);
    } catch (SQLException e2) {
        System.out.println("ERROR:Fallo en SQL: " + e2.getMessage());
    }
}
public ResultSet getRs() {
    return this.rs;
}


public void setQuery(String sql) throws SQLException {
    this.s.executeUpdate(sql);
}


public void cerrarConexion() throws SQLException {
    conexion.close();
}

}


