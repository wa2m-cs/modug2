package sv.org.arrupe.main;

import javax.swing.JOptionPane;
import sv.org.arrupe.utiles.Conexion;
import sv.org.arrupe.usuarios.MateriaCRUD;

public class MateriaMain {

    public static void main(String[] args) {
        try {
            Conexion con = new Conexion();
            MateriaCRUD materia = new MateriaCRUD(con);

            String op = JOptionPane.showInputDialog(
                    "CRUD MATERIA\n\n" +
                    "1) Insertar\n" +
                    "2) Buscar\n" +
                    "3) Actualizar\n" +
                    "4) Eliminar\n" +
                    "5) Listar\n"
            );

            if (op == null) { con.cerrarConexion(); return; }

            switch (op.trim()) {
                case "1": { // INSERTAR
                    String ids = JOptionPane.showInputDialog("Código de la materia:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    if (cod <= 0) {
                        JOptionPane.showMessageDialog(null, "El código debe ser mayor que 0.");
                        con.cerrarConexion();
                        return;
                    }

                    if (materia.existeMateria(cod)) {
                        JOptionPane.showMessageDialog(null, "Ya existe una materia con ese código.");
                        con.cerrarConexion();
                        return;
                    }

                    String nombre = JOptionPane.showInputDialog("Nombre de la materia (max 25):");
                    if (nombre == null) { con.cerrarConexion(); return; }
                    nombre = nombre.trim();

                    if (nombre.isEmpty() || nombre.length() > 25) {
                        JOptionPane.showMessageDialog(null, "Nombre inválido (no vacío, max 25).");
                        con.cerrarConexion();
                        return;
                    }

                    String desc = JOptionPane.showInputDialog("Descripción (max 100):");
                    if (desc == null) { con.cerrarConexion(); return; }
                    desc = desc.trim();

                    if (desc.isEmpty() || desc.length() > 100) {
                        JOptionPane.showMessageDialog(null, "Descripción inválida (no vacío, max 100).");
                        con.cerrarConexion();
                        return;
                    }

                    materia.insertar(cod, nombre, desc);
                    JOptionPane.showMessageDialog(null, "Materia insertada correctamente.");
                    break;
                }

                case "2": { // BUSCAR
                    String ids = JOptionPane.showInputDialog("Código de la materia a buscar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    String info = materia.buscarUno(cod);
                    if (info != null) JOptionPane.showMessageDialog(null, info);
                    else JOptionPane.showMessageDialog(null, "No se encontró la materia.");
                    break;
                }

                case "3": { // ACTUALIZAR
                    String ids = JOptionPane.showInputDialog("Código de la materia a actualizar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    if (!materia.existeMateria(cod)) {
                        JOptionPane.showMessageDialog(null, "No existe esa materia.");
                        con.cerrarConexion();
                        return;
                    }

                    String nombre = JOptionPane.showInputDialog("Nuevo nombre (max 25):");
                    if (nombre == null) { con.cerrarConexion(); return; }
                    nombre = nombre.trim();

                    if (nombre.isEmpty() || nombre.length() > 25) {
                        JOptionPane.showMessageDialog(null, "Nombre inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    String desc = JOptionPane.showInputDialog("Nueva descripción (max 100):");
                    if (desc == null) { con.cerrarConexion(); return; }
                    desc = desc.trim();

                    if (desc.isEmpty() || desc.length() > 100) {
                        JOptionPane.showMessageDialog(null, "Descripción inválida.");
                        con.cerrarConexion();
                        return;
                    }

                    materia.actualizar(cod, nombre, desc);
                    JOptionPane.showMessageDialog(null, "Materia actualizada.");
                    break;
                }

                case "4": { // ELIMINAR
                    String ids = JOptionPane.showInputDialog("Código de la materia a eliminar:");
                    if (ids == null) { con.cerrarConexion(); return; }

                    int cod;
                    try { cod = Integer.parseInt(ids.trim()); }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Código inválido.");
                        con.cerrarConexion();
                        return;
                    }

                    if (!materia.existeMateria(cod)) {
                        JOptionPane.showMessageDialog(null, "No existe esa materia.");
                        con.cerrarConexion();
                        return;
                    }

                    materia.eliminar(cod);
                    JOptionPane.showMessageDialog(null, "Materia eliminada.");
                    break;
                }

                case "5":
                    JOptionPane.showMessageDialog(null, materia.listarTodos());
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
