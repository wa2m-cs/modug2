
package sv.org.arrupe.utiles;
import java.sql.*;


public class Conexion {

    private Connection conexion = null;
    private Statement s = null;
    private ResultSet rs = null;
    private String ingreso = "";

    // Constructor
    public Conexion() throws SQLException {
        try {

            Class.forName("com.mysql.jdbc.Driver");

            conexion = DriverManager.getConnection("jdbc:mysql://localhost/estudiantesarrupe", "root", "");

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


