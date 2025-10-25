package managerconsultas;

import conexion.Conexion;
import query.Query;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ConsultasProfesor {
    private Scanner scanner = new Scanner(System.in);

    public void crearTablaProfesores() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(Query.CREATE_TABLE_PROFESORES);
            System.out.println("✓ Tabla profesores creada o ya existía.");
        } catch (Exception e) {
            System.err.println("✗ Error al crear tabla profesores: " + e.getMessage());
        }
    }

    public void insertarProfesor() {
        System.out.println("\n--- AGREGAR PROFESOR ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.INSERT_PROFESOR)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, apellido);
            pstmt.setString(3, especialidad);
            pstmt.executeUpdate();
            System.out.println("✓ Profesor insertado: " + nombre + " " + apellido);
        } catch (Exception e) {
            System.err.println("✗ Error al insertar profesor: " + e.getMessage());
        }
    }

    public void listarProfesores() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(Query.SELECT_ALL_PROFESORES)) {

            System.out.println("\n--- LISTA DE PROFESORES ---");
            boolean tieneDatos = false;
            while (rs.next()) {
                tieneDatos = true;
                System.out.println(
                        "ID: " + rs.getInt("id_profesor") + " | " +
                                "Nombre: " + rs.getString("nombre") + " " + rs.getString("apellido") + " | " +
                                "Especialidad: " + rs.getString("especialidad")
                );
            }
            if (!tieneDatos) {
                System.out.println("No hay profesores registrados.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al listar profesores: " + e.getMessage());
        }
    }

    public void buscarProfesorPorId() {
        System.out.print("Ingrese el ID del profesor: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.SELECT_PROFESOR_BY_ID)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("\n✓ Profesor encontrado:");
                System.out.println(
                        "ID: " + rs.getInt("id_profesor") +
                                "\nNombre: " + rs.getString("nombre") + " " + rs.getString("apellido") +
                                "\nEspecialidad: " + rs.getString("especialidad")
                );
            } else {
                System.out.println("✗ No se encontró ningún profesor con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("✗ Error al buscar profesor: " + e.getMessage());
        }
    }

    public void actualizarProfesor() {
        System.out.print("Ingrese el ID del profesor a actualizar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmtSelect = conn.prepareStatement(Query.SELECT_PROFESOR_BY_ID)) {
            pstmtSelect.setInt(1, id);
            ResultSet rs = pstmtSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("✗ No se encontró ningún profesor con ID: " + id);
                return;
            }

            System.out.println("\nProfesor actual:");
            System.out.println(
                    "ID: " + rs.getInt("id_profesor") +
                            "\nNombre: " + rs.getString("nombre") + " " + rs.getString("apellido") +
                            "\nEspecialidad: " + rs.getString("especialidad")
            );

            System.out.println("\nIngrese los nuevos datos:");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Apellido: ");
            String apellido = scanner.nextLine();
            System.out.print("Especialidad: ");
            String especialidad = scanner.nextLine();

            try (PreparedStatement pstmtUpdate = conn.prepareStatement(Query.UPDATE_PROFESOR)) {
                pstmtUpdate.setString(1, nombre);
                pstmtUpdate.setString(2, apellido);
                pstmtUpdate.setString(3, especialidad);
                pstmtUpdate.setInt(4, id);
                pstmtUpdate.executeUpdate();
                System.out.println("✓ Profesor actualizado exitosamente.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al actualizar profesor: " + e.getMessage());
        }
    }

    public void eliminarProfesor() {
        System.out.print("Ingrese el ID del profesor a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.DELETE_PROFESOR)) {
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("✓ Profesor eliminado exitosamente.");
            } else {
                System.out.println("✗ No se encontró ningún profesor con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("✗ Error al eliminar profesor: " + e.getMessage());
        }
    }
}