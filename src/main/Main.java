package main;

import managerconsultas.ConsultasEstudiante;
import managerconsultas.ConsultasProfesor;
import managerconsultas.ConsultasClase;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ConsultasEstudiante consultasEstudiante = new ConsultasEstudiante();
    private static ConsultasProfesor consultasProfesor = new ConsultasProfesor();
    private static ConsultasClase consultasClase = new ConsultasClase();

    public static void main(String[] args) {
        consultasEstudiante.crearTablaEstudiantes();
        consultasProfesor.crearTablaProfesores();
        consultasClase.crearTablaClasesAsignadas();

        System.out.println("=== SISTEMA DE GESTIÓN ACADÉMICA ===");

        while (true) {
            mostrarMenuPrincipal();
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    menuEstudiantes();
                    break;
                case 2:
                    menuProfesores();
                    break;
                case 3:
                    menuClases();
                    break;
                case 4:
                    System.out.println("¡Hasta luego!");
                    return;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Gestión de Estudiantes");
        System.out.println("2. Gestión de Profesores");
        System.out.println("3. Gestión de Clases");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuEstudiantes() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE ESTUDIANTES ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar todos los estudiantes");
            System.out.println("3. Buscar estudiante por ID");
            System.out.println("4. Actualizar estudiante");
            System.out.println("5. Eliminar estudiante");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    consultasEstudiante.insertarEstudiante();
                    break;
                case 2:
                    consultasEstudiante.listarEstudiantes();
                    break;
                case 3:
                    consultasEstudiante.buscarEstudiantePorId();
                    break;
                case 4:
                    consultasEstudiante.actualizarEstudiante();
                    break;
                case 5:
                    consultasEstudiante.eliminarEstudiante();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void menuProfesores() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE PROFESORES ---");
            System.out.println("1. Agregar profesor");
            System.out.println("2. Mostrar todos los profesores");
            System.out.println("3. Buscar profesor por ID");
            System.out.println("4. Actualizar profesor");
            System.out.println("5. Eliminar profesor");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    consultasProfesor.insertarProfesor();
                    break;
                case 2:
                    consultasProfesor.listarProfesores();
                    break;
                case 3:
                    consultasProfesor.buscarProfesorPorId();
                    break;
                case 4:
                    consultasProfesor.actualizarProfesor();
                    break;
                case 5:
                    consultasProfesor.eliminarProfesor();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    private static void menuClases() {
        while (true) {
            System.out.println("\n--- GESTIÓN DE CLASES ---");
            System.out.println("1. Asignar clase");
            System.out.println("2. Mostrar todas las clases");
            System.out.println("3. Mostrar clases por estudiante");
            System.out.println("4. Mostrar clases por profesor");
            System.out.println("5. Eliminar clase");
            System.out.println("6. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    consultasClase.asignarClase();
                    break;
                case 2:
                    consultasClase.listarTodasClases();
                    break;
                case 3:
                    consultasClase.listarClasesPorEstudiante();
                    break;
                case 4:
                    consultasClase.listarClasesPorProfesor();
                    break;
                case 5:
                    consultasClase.eliminarClase();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}