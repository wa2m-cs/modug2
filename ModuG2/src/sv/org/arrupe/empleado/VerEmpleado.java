
package sv.org.arrupe.empleado;
import java.sql.*;


public class VerEmpleado {
    public VerEmpleado() throws SQLException, ClassNotFoundException{
        try{
            Class.forName("com.mysql.jdbc.Driver");
            
            Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/modug2","root","");
            Statement s = conexion.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM Empleados");
             while (rs.next()) {
    // Vamos a mostrar los datos
            System.out.println("ID: " + rs.getInt(1) +
                    "\nNombre: " + rs.getString(2) +
                    "\nApellidos: " + rs.getString(3) +
                    "\nTelefono: " + rs.getString(4));

            System.out.println("******************************");
                }

// Cerrando la conexión con la base de datos NO OLVIDAR
            conexion.close();
            }
            catch (ClassNotFoundException e1) {
                // Por si el driver falla
                System.out.println("ERROR: Drive no encontrado" + e1.getMessage());
            }
            catch (SQLException e2) {
                // Error por si el login falla o la query es erronea
                System.out.println("ERROR: Fallo en SQL" + e2.getMessage());
            }

    }
    public static void main(String[] args) throws SQLException, ClassNotFoundException{
            new VerEmpleado();
        }
}
