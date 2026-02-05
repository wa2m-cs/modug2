package sv.org.arrupe.main;

import javax.swing.JOptionPane;
import sv.org.arrupe.utiles.Conexion;
import sv.org.arrupe.utiles.MatchAge;
import sv.org.arrupe.utiles.MatchNombreApellido;
import sv.org.arrupe.usuarios.AlumnoCRUD;

public class AlumnoMain {

    public static void main(String[] args) {
        try {
            Conexion con = new Conexion();
            AlumnoCRUD alumno = new AlumnoCRUD(con);

            String op = JOptionPane.showInputDialog(
                    "CRUD ALUMNO\n\n" +
                    "1) Insertar\n" +
                    "2) Buscar\n" +
                    "3) Actualizar\n" +
                    "4) Eliminar\n" +
                    "5) Listar\n"
            );

            if (op == null) {
                con.cerrarConexion();
                return;
            }

            switch (op.trim()) {
                case "1": { // INSERTAR
                    String ids = JOptionPane.showInputDialog("Ingrese el código del alumno:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try {
                        cod = Integer.parseInt(ids.trim());
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido (debe ser número).");
                        con.cerrarConexion();
                        return;
                    }

                    if (cod <= 0) {
                        JOptionPane.showMessageDialog(null, "El código debe ser mayor que 0.");
                        con.cerrarConexion();
                        return;
                    }

                    if (alumno.existeAlumno(cod)) {
                        JOptionPane.showMessageDialog(null, "Ya existe un alumno con ese código.");
                        con.cerrarConexion();
                        return;
                    }

                    String nombre = JOptionPane.showInputDialog("Ingrese el nombre:");
                    if (nombre == null) { con.cerrarConexion(); return; }
                    nombre = nombre.trim();

                    if (!MatchNombreApellido.compareNombreApellido(nombre)) {
                        JOptionPane.showMessageDialog(null, "Nombre inválido (solo letras y espacios).");
                        con.cerrarConexion();
                        return;
                    }

                    String apellido = JOptionPane.showInputDialog("Ingrese el apellido:");
                    if (apellido == null) { con.cerrarConexion(); return; }
                    apellido = apellido.trim();

                    if (!MatchNombreApellido.compareNombreApellido(apellido)) {
                        JOptionPane.showMessageDialog(null, "Apellido inválido (solo letras y espacios).");
                        con.cerrarConexion();
                        return;
                    }

                    String edadStr = JOptionPane.showInputDialog("Ingrese la edad (1-100):");
                    if (edadStr == null) { con.cerrarConexion(); return; }

                    int edad;
                    try {
                        edad = Integer.parseInt(edadStr.trim());
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Edad inválida (debe ser número).");
                        con.cerrarConexion();
                        return;
                    }

                    if (!MatchAge.compareAge(edad)) {
                        JOptionPane.showMessageDialog(null, "Edad inválida (rango 1-100).");
                        con.cerrarConexion();
                        return;
                    }

                    String direccion = JOptionPane.showInputDialog("Ingrese la dirección (max 100):");
                    if (direccion == null) { con.cerrarConexion(); return; }
                    direccion = direccion.trim();

                    if (direccion.isEmpty() || direccion.length() > 100) {
                        JOptionPane.showMessageDialog(null, "Dirección inválida (no vacía, max 100).");
                        con.cerrarConexion();
                        return;
                    }

                    alumno.insertar(cod, nombre, apellido, edad, direccion);
                    JOptionPane.showMessageDialog(null, "Alumno insertado correctamente.");
                    break;
                }

                case "2": { // BUSCAR
                    String ids = JOptionPane.showInputDialog("Código del alumno a buscar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    String info = alumno.buscarUno(cod);
                    if (info != null) JOptionPane.showMessageDialog(null, info);
                    else JOptionPane.showMessageDialog(null, "No se encontró el alumno.");
                    break;
                }

                case "3": { // ACTUALIZAR
                    String ids = JOptionPane.showInputDialog("Código del alumno a actualizar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    if (!alumno.existeAlumno(cod)) {
                        JOptionPane.showMessageDialog(null, "No existe ese alumno.");
                        con.cerrarConexion();
                        return;
                    }

                    String nombre = JOptionPane.showInputDialog("Nuevo nombre:");
                    if (nombre == null) { con.cerrarConexion(); return; }
                    nombre = nombre.trim();

                    if (!MatchNombreApellido.compareNombreApellido(nombre)) {
                        JOptionPane.showMessageDialog(null, "Nombre inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    String apellido = JOptionPane.showInputDialog("Nuevo apellido:");
                    if (apellido == null) { con.cerrarConexion(); return; }
                    apellido = apellido.trim();

                    if (!MatchNombreApellido.compareNombreApellido(apellido)) {
                        JOptionPane.showMessageDialog(null, "Apellido inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    String edadStr = JOptionPane.showInputDialog("Nueva edad (1-100):");
                    if (edadStr == null) { con.cerrarConexion(); return; }

                    int edad;
                    try { edad = Integer.parseInt(edadStr.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Edad inválida.");
                        con.cerrarConexion();
                        return;
                    }

                    if (!MatchAge.compareAge(edad)) {
                        JOptionPane.showMessageDialog(null, "Edad inválida (1-100).");
                        con.cerrarConexion();
                        return;
                    }

                    String direccion = JOptionPane.showInputDialog("Nueva dirección (max 100):");
                    if (direccion == null) { con.cerrarConexion(); return; }
                    direccion = direccion.trim();

                    if (direccion.isEmpty() || direccion.length() > 100) {
                        JOptionPane.showMessageDialog(null, "Dirección inválida.");
                        con.cerrarConexion();
                        return;
                    }

                    alumno.actualizar(cod, nombre, apellido, edad, direccion);
                    JOptionPane.showMessageDialog(null, "Alumno actualizado.");
                    break;
                }

                case "4": { // ELIMINAR
                    String ids = JOptionPane.showInputDialog("Código del alumno a eliminar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    if (!alumno.existeAlumno(cod)) {
                        JOptionPane.showMessageDialog(null, "No existe ese alumno.");
                        con.cerrarConexion();
                        return;
                    }

                    alumno.eliminar(cod);
                    JOptionPane.showMessageDialog(null, "Alumno eliminado.");
                    break;
                }

                case "5": // LISTAR
                    JOptionPane.showMessageDialog(null, alumno.listarTodos());
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida.");
            }

            con.cerrarConexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
