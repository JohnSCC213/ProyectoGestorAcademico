package query;

public class Query {
    public static final String CREATE_TABLE_ESTUDIANTES =
            "CREATE TABLE IF NOT EXISTS estudiantes (" +
                    "id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT NOT NULL, " +
                    "apellido TEXT NOT NULL, " +
                    "correo TEXT UNIQUE, " +
                    "fecha_nacimiento TEXT" +
                    ");";

    public static final String CREATE_TABLE_PROFESORES =
            "CREATE TABLE IF NOT EXISTS profesores (" +
                    "id_profesor INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT NOT NULL, " +
                    "apellido TEXT NOT NULL, " +
                    "especialidad TEXT NOT NULL" +
                    ");";

    public static final String CREATE_TABLE_CLASES_ASIGNADAS =
            "CREATE TABLE IF NOT EXISTS clases_asignadas (" +
                    "id_clase INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "id_estudiante INTEGER, " +
                    "id_profesor INTEGER, " +
                    "nombre_clase TEXT NOT NULL, " +
                    "horario TEXT NOT NULL, " +
                    "FOREIGN KEY (id_estudiante) REFERENCES estudiantes(id_estudiante), " +
                    "FOREIGN KEY (id_profesor) REFERENCES profesores(id_profesor)" +
                    ");";

    public static final String INSERT_ESTUDIANTE =
            "INSERT INTO estudiantes(nombre, apellido, correo, fecha_nacimiento) VALUES(?, ?, ?, ?);";

    public static final String SELECT_ALL_ESTUDIANTES =
            "SELECT * FROM estudiantes;";

    public static final String SELECT_ESTUDIANTE_BY_ID =
            "SELECT * FROM estudiantes WHERE id_estudiante = ?;";

    public static final String UPDATE_ESTUDIANTE =
            "UPDATE estudiantes SET nombre = ?, apellido = ?, correo = ?, fecha_nacimiento = ? WHERE id_estudiante = ?;";

    public static final String DELETE_ESTUDIANTE =
            "DELETE FROM estudiantes WHERE id_estudiante = ?;";

    public static final String INSERT_PROFESOR =
            "INSERT INTO profesores(nombre, apellido, especialidad) VALUES(?, ?, ?);";

    public static final String SELECT_ALL_PROFESORES =
            "SELECT * FROM profesores;";

    public static final String SELECT_PROFESOR_BY_ID =
            "SELECT * FROM profesores WHERE id_profesor = ?;";

    public static final String UPDATE_PROFESOR =
            "UPDATE profesores SET nombre = ?, apellido = ?, especialidad = ? WHERE id_profesor = ?;";

    public static final String DELETE_PROFESOR =
            "DELETE FROM profesores WHERE id_profesor = ?;";

    public static final String INSERT_CLASE =
            "INSERT INTO clases_asignadas(nombre_clase, horario, id_profesor, id_estudiante) VALUES(?, ?, ?, ?);";

    public static final String SELECT_ALL_CLASES =
            "SELECT ca.*, p.nombre || ' ' || p.apellido as nombre_profesor, " +
                    "e.nombre || ' ' || e.apellido as nombre_estudiante " +
                    "FROM clases_asignadas ca " +
                    "LEFT JOIN profesores p ON ca.id_profesor = p.id_profesor " +
                    "LEFT JOIN estudiantes e ON ca.id_estudiante = e.id_estudiante;";

    public static final String SELECT_CLASES_BY_ESTUDIANTE =
            "SELECT ca.*, p.nombre || ' ' || p.apellido as nombre_profesor " +
                    "FROM clases_asignadas ca " +
                    "LEFT JOIN profesores p ON ca.id_profesor = p.id_profesor " +
                    "WHERE ca.id_estudiante = ?;";

    public static final String SELECT_CLASES_BY_PROFESOR =
            "SELECT ca.*, e.nombre || ' ' || e.apellido as nombre_estudiante " +
                    "FROM clases_asignadas ca " +
                    "LEFT JOIN estudiantes e ON ca.id_estudiante = e.id_estudiante " +
                    "WHERE ca.id_profesor = ?;";

    public static final String DELETE_CLASE =
            "DELETE FROM clases_asignadas WHERE id_clase = ?;";
}