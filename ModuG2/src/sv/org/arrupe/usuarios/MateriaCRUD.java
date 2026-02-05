package sv.org.arrupe.usuarios;

import java.sql.ResultSet;
import java.sql.SQLException;
import sv.org.arrupe.utiles.Conexion;

public class MateriaCRUD {
    private final Conexion con;

    public MateriaCRUD(Conexion con) {
        this.con = con;
    }

    public boolean existeMateria(int cod) throws SQLException {
        con.setRs("SELECT cod_materia FROM materia WHERE cod_materia=" + cod);
        ResultSet rs = con.getRs();
        return rs != null && rs.next();
    }

    public void insertar(int cod, String nombre, String descripcion) throws SQLException {
        String sql = "INSERT INTO materia (cod_materia, Nombre, Descripcion) VALUES (" +
                cod + ",\"" + nombre + "\",\"" + descripcion + "\")";
        con.setQuery(sql);
    }

    public String buscarUno(int cod) throws SQLException {
        con.setRs("SELECT * FROM materia WHERE cod_materia=" + cod);
        ResultSet rs = con.getRs();
        if (rs != null && rs.next()) {
            return "COD: " + rs.getInt("cod_materia") +
                    "\nNombre: " + rs.getString("Nombre") +
                    "\nDescripción: " + rs.getString("Descripcion");
        }
        return null;
    }

    public void actualizar(int cod, String nombre, String descripcion) throws SQLException {
        String sql = "UPDATE materia SET " +
                "Nombre=\"" + nombre + "\"," +
                "Descripcion=\"" + descripcion + "\" " +
                "WHERE cod_materia=" + cod;
        con.setQuery(sql);
    }

    public void eliminar(int cod) throws SQLException {
        con.setQuery("DELETE FROM materia WHERE cod_materia=" + cod);
    }

    public String listarTodos() throws SQLException {
        con.setRs("SELECT * FROM materia ORDER BY cod_materia");
        ResultSet rs = con.getRs();

        StringBuilder sb = new StringBuilder();
        boolean hay = false;

        while (rs != null && rs.next()) {
            hay = true;
            sb.append("COD: ").append(rs.getInt("cod_materia"))
              .append(" | ").append(rs.getString("Nombre"))
              .append("\nDesc: ").append(rs.getString("Descripcion"))
              .append("\n---------------------------------\n");
        }
        return hay ? sb.toString() : "No hay materias registradas.";
    }
}
