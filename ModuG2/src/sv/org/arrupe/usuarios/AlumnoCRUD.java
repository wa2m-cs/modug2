package sv.org.arrupe.usuarios;

import java.sql.ResultSet;
import java.sql.SQLException;
import sv.org.arrupe.utiles.Conexion;

public class AlumnoCRUD {
    private final Conexion con;

    public AlumnoCRUD(Conexion con) {
        this.con = con;
    }

    public boolean existeAlumno(int cod) throws SQLException {
        con.setRs("SELECT cod_alumno FROM alumno WHERE cod_alumno=" + cod);
        ResultSet rs = con.getRs();
        return rs != null && rs.next();
    }

    public void insertar(int cod, String nombre, String apellido, int edad, String direccion) throws SQLException {
        String sql = "INSERT INTO alumno (cod_alumno, Nombre, Apellido, Edad, Direccion) VALUES (" +
                cod + ",\"" + nombre + "\",\"" + apellido + "\"," + edad + ",\"" + direccion + "\")";
        con.setQuery(sql);
    }

    public String buscarUno(int cod) throws SQLException {
        con.setRs("SELECT * FROM alumno WHERE cod_alumno=" + cod);
        ResultSet rs = con.getRs();
        if (rs != null && rs.next()) {
            return "COD: " + rs.getInt("cod_alumno") +
                    "\nNombre: " + rs.getString("Nombre") +
                    "\nApellido: " + rs.getString("Apellido") +
                    "\nEdad: " + rs.getInt("Edad") +
                    "\nDirección: " + rs.getString("Direccion");
        }
        return null;
    }

    public void actualizar(int cod, String nombre, String apellido, int edad, String direccion) throws SQLException {
        String sql = "UPDATE alumno SET " +
                "Nombre=\"" + nombre + "\"," +
                "Apellido=\"" + apellido + "\"," +
                "Edad=" + edad + "," +
                "Direccion=\"" + direccion + "\" " +
                "WHERE cod_alumno=" + cod;
        con.setQuery(sql);
    }

    public void eliminar(int cod) throws SQLException {
        con.setQuery("DELETE FROM alumno WHERE cod_alumno=" + cod);
    }

    public String listarTodos() throws SQLException {
        con.setRs("SELECT * FROM alumno ORDER BY cod_alumno");
        ResultSet rs = con.getRs();

        StringBuilder sb = new StringBuilder();
        boolean hay = false;

        while (rs != null && rs.next()) {
            hay = true;
            sb.append("COD: ").append(rs.getInt("cod_alumno"))
              .append(" | ").append(rs.getString("Nombre"))
              .append(" ").append(rs.getString("Apellido"))
              .append(" | Edad: ").append(rs.getInt("Edad"))
              .append("\nDirección: ").append(rs.getString("Direccion"))
              .append("\n---------------------------------\n");
        }
        return hay ? sb.toString() : "No hay alumnos registrados.";
    }
}
