package managerconsultas;

import conexion.Conexion;
import query.Query;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ConsultasEstudiante {
    private Scanner scanner = new Scanner(System.in);

    public void crearTablaEstudiantes() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(Query.CREATE_TABLE_ESTUDIANTES);
            System.out.println("✓ Tabla estudiantes creada o ya existía.");
        } catch (Exception e) {
            System.err.println("✗ Error al crear tabla estudiantes: " + e.getMessage());
        }
    }

    public void insertarEstudiante() {
        System.out.println("\n--- AGREGAR ESTUDIANTE ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Correo: ");
        String correo = scanner.nextLine();
        System.out.print("Fecha de Nacimiento (YYYY-MM-DD): ");
        String fechaNacimiento = scanner.nextLine();

        Connection conn = null;
        try {
            conn = Conexion.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement pstmt = conn.prepareStatement(Query.INSERT_ESTUDIANTE);
            pstmt.setString(1, nombre);
            pstmt.setString(2, apellido);
            pstmt.setString(3, correo);
            pstmt.setString(4, fechaNacimiento);

            int filasAfectadas = pstmt.executeUpdate();
            conn.commit();

            if (filasAfectadas > 0) {
                System.out.println("✅ Estudiante insertado: " + nombre + " " + apellido);
            }

            pstmt.close();
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    System.err.println("Error en rollback: " + ex.getMessage());
                }
            }
            System.err.println("❌ Error al insertar estudiante: " + e.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception e) {
                    System.err.println("Error cerrando conexión: " + e.getMessage());
                }
            }
        }
    }

    public void listarEstudiantes() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(Query.SELECT_ALL_ESTUDIANTES)) {

            System.out.println("\n--- LISTA DE ESTUDIANTES ---");
            boolean tieneDatos = false;
            while (rs.next()) {
                tieneDatos = true;
                System.out.println(
                        "ID: " + rs.getInt("id_estudiante") + " | " +
                                "Nombre: " + rs.getString("nombre") + " " + rs.getString("apellido") + " | " +
                                "Correo: " + rs.getString("correo") + " | " +
                                "Fecha Nac: " + rs.getString("fecha_nacimiento")
                );
            }
            if (!tieneDatos) {
                System.out.println("No hay estudiantes registrados.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al listar estudiantes: " + e.getMessage());
        }
    }

    public void buscarEstudiantePorId() {
        System.out.print("Ingrese el ID del estudiante: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.SELECT_ESTUDIANTE_BY_ID)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("\n✓ Estudiante encontrado:");
                System.out.println(
                        "ID: " + rs.getInt("id_estudiante") +
                                "\nNombre: " + rs.getString("nombre") + " " + rs.getString("apellido") +
                                "\nCorreo: " + rs.getString("correo") +
                                "\nFecha Nacimiento: " + rs.getString("fecha_nacimiento")
                );
            } else {
                System.out.println("✗ No se encontró ningún estudiante con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("✗ Error al buscar estudiante: " + e.getMessage());
        }
    }

    public void actualizarEstudiante() {
        System.out.print("Ingrese el ID del estudiante a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmtSelect = conn.prepareStatement(Query.SELECT_ESTUDIANTE_BY_ID)) {
            pstmtSelect.setInt(1, id);
            ResultSet rs = pstmtSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("✗ No se encontró ningún estudiante con ID: " + id);
                return;
            }

            System.out.println("\nEstudiante actual:");
            System.out.println(
                    "ID: " + rs.getInt("id_estudiante") +
                            "\nNombre: " + rs.getString("nombre") + " " + rs.getString("apellido") +
                            "\nCorreo: " + rs.getString("correo") +
                            "\nFecha Nacimiento: " + rs.getString("fecha_nacimiento")
            );

            System.out.println("\nIngrese los nuevos datos:");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Apellido: ");
            String apellido = scanner.nextLine();
            System.out.print("Correo: ");
            String correo = scanner.nextLine();
            System.out.print("Fecha de Nacimiento (YYYY-MM-DD): ");
            String fechaNacimiento = scanner.nextLine();

            try (PreparedStatement pstmtUpdate = conn.prepareStatement(Query.UPDATE_ESTUDIANTE)) {
                pstmtUpdate.setString(1, nombre);
                pstmtUpdate.setString(2, apellido);
                pstmtUpdate.setString(3, correo);
                pstmtUpdate.setString(4, fechaNacimiento);
                pstmtUpdate.setInt(5, id);
                pstmtUpdate.executeUpdate();
                System.out.println("✓ Estudiante actualizado exitosamente.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al actualizar estudiante: " + e.getMessage());
        }
    }

    public void eliminarEstudiante() {
        System.out.print("Ingrese el ID del estudiante a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.DELETE_ESTUDIANTE)) {
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("✓ Estudiante eliminado exitosamente.");
            } else {
                System.out.println("✗ No se encontró ningún estudiante con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("✗ Error al eliminar estudiante: " + e.getMessage());
        }
    }
}