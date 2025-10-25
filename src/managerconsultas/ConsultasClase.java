package managerconsultas;

import conexion.Conexion;
import query.Query;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ConsultasClase {
    private Scanner scanner = new Scanner(System.in);

    public void crearTablaClasesAsignadas() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(Query.CREATE_TABLE_CLASES_ASIGNADAS);
            System.out.println("✓ Tabla clases_asignadas creada o ya existía.");
        } catch (Exception e) {
            System.err.println("✗ Error al crear tabla clases_asignadas: " + e.getMessage());
        }
    }

    public void asignarClase() {
        System.out.println("\n--- ASIGNAR CLASE ---");
        System.out.print("Nombre de la clase: ");
        String nombreClase = scanner.nextLine();
        System.out.print("Horario: ");
        String horario = scanner.nextLine();
        System.out.print("ID del profesor: ");
        int idProfesor = scanner.nextInt();
        System.out.print("ID del estudiante: ");
        int idEstudiante = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.INSERT_CLASE)) {
            pstmt.setString(1, nombreClase);
            pstmt.setString(2, horario);
            pstmt.setInt(3, idProfesor);
            pstmt.setInt(4, idEstudiante);
            pstmt.executeUpdate();
            System.out.println("✓ Clase asignada: " + nombreClase);
        } catch (Exception e) {
            System.err.println("✗ Error al asignar clase: " + e.getMessage());
        }
    }

    public void listarTodasClases() {
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(Query.SELECT_ALL_CLASES)) {

            System.out.println("\n--- TODAS LAS CLASES ASIGNADAS ---");
            boolean tieneDatos = false;
            while (rs.next()) {
                tieneDatos = true;
                System.out.println(
                        "ID: " + rs.getInt("id_clase") + " | " +
                                rs.getString("nombre_clase") + " | " +
                                rs.getString("horario") + " | " +
                                "Profesor: " + rs.getString("nombre_profesor") + " | " +
                                "Estudiante: " + rs.getString("nombre_estudiante")
                );
            }
            if (!tieneDatos) {
                System.out.println("No hay clases asignadas.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al listar clases: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void listarClasesPorEstudiante() {
        System.out.print("Ingrese el ID del estudiante: ");
        int idEstudiante = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.SELECT_CLASES_BY_ESTUDIANTE)) {
            pstmt.setInt(1, idEstudiante);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- CLASES DEL ESTUDIANTE ID: " + idEstudiante + " ---");
            boolean tieneDatos = false;
            while (rs.next()) {
                tieneDatos = true;
                System.out.println(
                        "ID: " + rs.getInt("id_clase") + " | " +
                                rs.getString("nombre_clase") + " | " +
                                rs.getString("horario") + " | " +
                                "Profesor: " + rs.getString("nombre_profesor")
                );
            }
            if (!tieneDatos) {
                System.out.println("El estudiante no tiene clases asignadas.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al listar clases del estudiante: " + e.getMessage());
        }
    }

    public void listarClasesPorProfesor() {
        System.out.print("Ingrese el ID del profesor: ");
        int idProfesor = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.SELECT_CLASES_BY_PROFESOR)) {
            pstmt.setInt(1, idProfesor);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- CLASES DEL PROFESOR ID: " + idProfesor + " ---");
            boolean tieneDatos = false;
            while (rs.next()) {
                tieneDatos = true;
                System.out.println(
                        "ID: " + rs.getInt("id_clase") + " | " +
                                rs.getString("nombre_clase") + " | " +
                                rs.getString("horario") + " | " +
                                "Estudiante: " + rs.getString("nombre_estudiante")
                );
            }
            if (!tieneDatos) {
                System.out.println("El profesor no tiene clases asignadas.");
            }
        } catch (Exception e) {
            System.err.println("✗ Error al listar clases del profesor: " + e.getMessage());
        }
    }

    public void eliminarClase() {
        System.out.print("Ingrese el ID de la clase a eliminar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(Query.DELETE_CLASE)) {
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("✓ Clase eliminada exitosamente.");
            } else {
                System.out.println("✗ No se encontró ninguna clase con ID: " + id);
            }
        } catch (Exception e) {
            System.err.println("✗ Error al eliminar clase: " + e.getMessage());
        }
    }
}