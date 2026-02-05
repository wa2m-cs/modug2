package sv.org.arrupe.usuarios;

import java.sql.ResultSet;
import java.sql.SQLException;
import sv.org.arrupe.utiles.Conexion;

public class AlumnoMateriaCRUD {
    private final Conexion con;

    public AlumnoMateriaCRUD(Conexion con) {
        this.con = con;
    }

    public boolean existeRelacion(int codAlumno, int codMateria) throws SQLException {
        con.setRs("SELECT cod_alumno, cod_materia FROM alumno_materia WHERE cod_alumno=" +
                codAlumno + " AND cod_materia=" + codMateria);
        ResultSet rs = con.getRs();
        return rs != null && rs.next();
    }

    public void asignar(int codAlumno, int codMateria) throws SQLException {
        String sql = "INSERT INTO alumno_materia (cod_alumno, cod_materia) VALUES (" +
                codAlumno + "," + codMateria + ")";
        con.setQuery(sql);
    }

    public void quitar(int codAlumno, int codMateria) throws SQLException {
        String sql = "DELETE FROM alumno_materia WHERE cod_alumno=" + codAlumno +
                " AND cod_materia=" + codMateria;
        con.setQuery(sql);
    }

    public String listarTodo() throws SQLException {
        String sql =
            "SELECT a.cod_alumno, a.Nombre AS AlumnoNombre, a.Apellido AS AlumnoApellido, " +
            "m.cod_materia, m.Nombre AS MateriaNombre " +
            "FROM alumno_materia am " +
            "JOIN alumno a ON a.cod_alumno = am.cod_alumno " +
            "JOIN materia m ON m.cod_materia = am.cod_materia " +
            "ORDER BY a.cod_alumno, m.cod_materia";

        con.setRs(sql);
        ResultSet rs = con.getRs();

        StringBuilder sb = new StringBuilder();
        boolean hay = false;

        while (rs != null && rs.next()) {
            hay = true;
            sb.append("Alumno: ")
              .append(rs.getInt("cod_alumno")).append(" - ")
              .append(rs.getString("AlumnoNombre")).append(" ")
              .append(rs.getString("AlumnoApellido"))
              .append("\nMateria: ")
              .append(rs.getInt("cod_materia")).append(" - ")
              .append(rs.getString("MateriaNombre"))
              .append("\n---------------------------------\n");
        }

        return hay ? sb.toString() : "No hay asignaciones registradas.";
    }

    public String materiasDeAlumno(int codAlumno) throws SQLException {
        String sql =
            "SELECT a.cod_alumno, a.Nombre AS AlumnoNombre, a.Apellido AS AlumnoApellido, " +
            "m.cod_materia, m.Nombre AS MateriaNombre, m.Descripcion " +
            "FROM alumno a " +
            "JOIN alumno_materia am ON am.cod_alumno = a.cod_alumno " +
            "JOIN materia m ON m.cod_materia = am.cod_materia " +
            "WHERE a.cod_alumno=" + codAlumno +
            " ORDER BY m.cod_materia";

        con.setRs(sql);
        ResultSet rs = con.getRs();

        StringBuilder sb = new StringBuilder();
        boolean hay = false;

        while (rs != null && rs.next()) {
            if (!hay) {
                hay = true;
                sb.append("Alumno: ")
                  .append(rs.getInt("cod_alumno")).append(" - ")
                  .append(rs.getString("AlumnoNombre")).append(" ")
                  .append(rs.getString("AlumnoApellido"))
                  .append("\n\nMaterias:\n");
            }

            sb.append("• ")
              .append(rs.getString("MateriaNombre"))
              .append("\n  ").append(rs.getString("Descripcion"))
              .append("\n");
        }

        return hay ? sb.toString() : "Ese alumno no tiene materias asignadas (o no existe).";
    }
}
