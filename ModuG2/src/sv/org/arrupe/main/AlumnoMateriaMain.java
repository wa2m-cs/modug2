
package sv.org.arrupe.main;

import javax.swing.JOptionPane;
import sv.org.arrupe.utiles.Conexion;
import sv.org.arrupe.usuarios.*;

public class AlumnoMateriaMain {

    public static void main(String[] args) {
        try {
            Conexion con = new Conexion();

            AlumnoCRUD alumno = new AlumnoCRUD(con);
            MateriaCRUD materia = new MateriaCRUD(con);
            AlumnoMateriaCRUD am = new AlumnoMateriaCRUD(con);

            String op = JOptionPane.showInputDialog(
                    "CRUD ALUMNO_MATERIA\n\n" +
                    "1) Asignar materia a alumno\n" +
                    "2) Quitar materia a alumno\n" +
                    "3) Listar asignaciones\n" +
                    "4) Materias de un alumno (Reporte #2)\n"
            );

            if (op == null) { con.cerrarConexion(); return; }

            switch (op.trim()) {

                case "1": { // ASIGNAR
                    int codAlumno = pedirCod("Código del alumno:");
                    if (codAlumno == -1) { con.cerrarConexion(); return; }

                    if (!alumno.existeAlumno(codAlumno)) {
                        JOptionPane.showMessageDialog(null, "No existe ese alumno.");
                        con.cerrarConexion();
                        return;
                    }

                    int codMateria = pedirCod("Código de la materia:");
                    if (codMateria == -1) { con.cerrarConexion(); return; }

                    if (!materia.existeMateria(codMateria)) {
                        JOptionPane.showMessageDialog(null, "No existe esa materia.");
                        con.cerrarConexion();
                        return;
                    }

                    if (am.existeRelacion(codAlumno, codMateria)) {
                        JOptionPane.showMessageDialog(null, "Ya está asignada esa materia a ese alumno.");
                        con.cerrarConexion();
                        return;
                    }

                    am.asignar(codAlumno, codMateria);
                    JOptionPane.showMessageDialog(null, "Asignación realizada con éxito.");
                    break;
                }

                case "2": { // QUITAR
                    int codAlumno = pedirCod("Código del alumno:");
                    if (codAlumno == -1) { con.cerrarConexion(); return; }

                    int codMateria = pedirCod("Código de la materia:");
                    if (codMateria == -1) { con.cerrarConexion(); return; }

                    if (!am.existeRelacion(codAlumno, codMateria)) {
                        JOptionPane.showMessageDialog(null, "No existe esa asignación.");
                        con.cerrarConexion();
                        return;
                    }

                    am.quitar(codAlumno, codMateria);
                    JOptionPane.showMessageDialog(null, "Asignación eliminada.");
                    break;
                }

                case "3":
                    JOptionPane.showMessageDialog(null, am.listarTodo());
                    break;

                case "4": {
                    int codAlumno = pedirCod("Código del alumno:");
                    if (codAlumno == -1) { con.cerrarConexion(); return; }

                    JOptionPane.showMessageDialog(null, am.materiasDeAlumno(codAlumno));
                    break;
                }

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }

            con.cerrarConexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private static int pedirCod(String msg) {
        String ids = JOptionPane.showInputDialog(msg);
        if (ids == null) return -1;

        int cod;
        try { cod = Integer.parseInt(ids.trim()); }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Código inválido.");
            return -1;
        }

        if (cod <= 0) {
            JOptionPane.showMessageDialog(null, "Debe ser mayor que 0.");
            return -1;
        }

        return cod;
    }
}
