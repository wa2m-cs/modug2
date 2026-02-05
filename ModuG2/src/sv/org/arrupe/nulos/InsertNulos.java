
package sv.org.arrupe.nulos;
import java.sql.ResultSet;
import java.sql.SQLException;
import sv.org.arrupe.util.conexion;
public class InsertNulos {
    public static void main(String[] args) throws SQLException {

    conexion con = new conexion();
    //String sql = "insert into empleados values(7,'','castillo',null)";
    //con.setQuery(sql);

    String sql = "select nombres from empleados ";
    ResultSet rs;

    con.setRs(sql);
    rs = con.getRs();

    String nombre;

    while (rs.next()) {
        nombre = rs.getString(1);

        if (nombre == null) {
            System.out.println("Nombre 'Null': " + nombre);
        } else if (nombre.equals("")) {
            System.out.println("Nombre Vacio: " + nombre);
        } else {
            System.out.println("Nombre Con Datos: " + nombre);
        }
    }

    con.cerrarConexion();
}

}
