import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DATABASE_NAME = getConfig("BIBLIOTECA_DB_NAME", "biblioteca_db");
    private static final String SERVER_URL = getConfig("BIBLIOTECA_DB_SERVER_URL", "jdbc:mysql://localhost:3306/");
    private static final String DATABASE_URL = getConfig(
            "BIBLIOTECA_DB_URL",
            SERVER_URL + DATABASE_NAME + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
    );
    private static final String DB_USER = getConfig("BIBLIOTECA_DB_USER", "root");
    private static final String DB_PASSWORD = getConfig("BIBLIOTECA_DB_PASSWORD", "");
    private static final Path SQL_FILE = Path.of("biblioteca.sql");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ejecutarScriptCreacion();

            try (Connection connection = DriverManager.getConnection(DATABASE_URL, DB_USER, DB_PASSWORD)) {
                crearProcedimientoPrestamosSocio(connection);

                if (args.length > 0) {
                    ejecutarComando(args, scanner, connection);
                } else {
                    mostrarMenu(scanner, connection);
                }
            }
        } catch (SQLException | IOException | NumberFormatException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static String getConfig(String key, String defaultValue) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            value = System.getProperty(key);
        }
        return value == null || value.isBlank() ? defaultValue : value;
    }

    private static void ejecutarScriptCreacion() throws IOException, SQLException {
        if (!Files.exists(SQL_FILE)) {
            throw new IOException("No se encuentra el archivo " + SQL_FILE.toAbsolutePath());
        }

        try (Connection connection = DriverManager.getConnection(SERVER_URL, DB_USER, DB_PASSWORD);
             Statement statement = connection.createStatement()) {
            if (estructuraYaCreada(connection)) {
                return;
            }

            String script = Files.readString(SQL_FILE, StandardCharsets.UTF_8);
            List<String> sentencias = dividirSentenciasSql(script);
            for (String sentencia : sentencias) {
                if (!sentencia.isBlank()) {
                    statement.execute(sentencia);
                }
            }
        }
    }

    private static boolean estructuraYaCreada(Connection connection) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = ?
                  AND table_name IN ('socios', 'prestamos')
                """;

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, DATABASE_NAME);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) == 2;
            }
        }
    }

    private static List<String> dividirSentenciasSql(String script) {
        List<String> sentencias = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean dentroComillaSimple = false;
        boolean dentroComillaDoble = false;

        String[] lineas = script.replace("\r\n", "\n").replace('\r', '\n').split("\n");
        for (String linea : lineas) {
            String limpia = linea.stripLeading();
            if (limpia.startsWith("--") || limpia.startsWith("#") || limpia.isBlank()) {
                continue;
            }

            for (int i = 0; i < linea.length(); i++) {
                char c = linea.charAt(i);
                char anterior = i > 0 ? linea.charAt(i - 1) : '\0';

                if (c == '\'' && anterior != '\\' && !dentroComillaDoble) {
                    dentroComillaSimple = !dentroComillaSimple;
                } else if (c == '"' && anterior != '\\' && !dentroComillaSimple) {
                    dentroComillaDoble = !dentroComillaDoble;
                }

                if (c == ';' && !dentroComillaSimple && !dentroComillaDoble) {
                    sentencias.add(actual.toString().trim());
                    actual.setLength(0);
                } else {
                    actual.append(c);
                }
            }
            actual.append('\n');
        }

        if (!actual.toString().isBlank()) {
            sentencias.add(actual.toString().trim());
        }

        return sentencias;
    }

    private static void crearProcedimientoPrestamosSocio(Connection connection) throws SQLException {
        String eliminar = "DROP PROCEDURE IF EXISTS prestamos_por_socio";
        String crear = """
                CREATE PROCEDURE prestamos_por_socio(IN p_id_socio INT)
                BEGIN
                    SELECT p.id_prestamo,
                           p.id_socio,
                           p.libro,
                           p.fecha_prestamo,
                           p.fecha_devolucion
                    FROM prestamos p
                    WHERE p.id_socio = p_id_socio
                    ORDER BY p.fecha_prestamo DESC, p.id_prestamo DESC;
                END
                """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(eliminar);
            statement.execute(crear);
        }
    }

    private static void ejecutarComando(String[] args, Scanner scanner, Connection connection) throws SQLException {
        String comando = args[0].toLowerCase();

        switch (comando) {
            case "insertar-prepared" -> insertarSocioPrepared(scanner, connection);
            case "insertar-statement" -> insertarSocioStatement(scanner, connection);
            case "eliminar" -> {
                if (args.length < 2) {
                    throw new IllegalArgumentException("Uso: java Main eliminar <id_socio>");
                }
                eliminarSocio(connection, Integer.parseInt(args[1]));
            }
            case "actualizar-telefono" -> actualizarTelefono(scanner, connection);
            case "listar" -> listarSocios(connection);
            case "prestamos" -> {
                int idSocio = args.length >= 2 ? Integer.parseInt(args[1]) : leerEntero(scanner, "Id del socio: ");
                mostrarPrestamosPorSocio(connection, idSocio);
            }
            default -> mostrarAyudaComandos();
        }
    }

    private static void mostrarMenu(Scanner scanner, Connection connection) throws SQLException {
        int opcion;
        do {
            System.out.println();
            System.out.println("=== Biblioteca ===");
            System.out.println("1. Insertar socio con PreparedStatement");
            System.out.println("2. Insertar socio con Statement");
            System.out.println("3. Eliminar socio");
            System.out.println("4. Actualizar telefono de socio");
            System.out.println("5. Listar socios");
            System.out.println("6. Mostrar prestamos de un socio");
            System.out.println("0. Salir");
            opcion = leerEntero(scanner, "Opcion: ");

            switch (opcion) {
                case 1 -> insertarSocioPrepared(scanner, connection);
                case 2 -> insertarSocioStatement(scanner, connection);
                case 3 -> eliminarSocio(connection, leerEntero(scanner, "Id del socio a eliminar: "));
                case 4 -> actualizarTelefono(scanner, connection);
                case 5 -> listarSocios(connection);
                case 6 -> mostrarPrestamosPorSocio(connection, leerEntero(scanner, "Id del socio: "));
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private static void insertarSocioPrepared(Scanner scanner, Connection connection) throws SQLException {
        Socio socio = leerSocio(scanner);
        if (existeEmail(connection, socio.email())) {
            System.out.println("Ya existe un socio con ese email.");
            return;
        }

        String sql = "INSERT INTO socios (nombre, email, telefono) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, socio.nombre());
            preparedStatement.setString(2, socio.email());
            preparedStatement.setString(3, socio.telefono());
            int filas = preparedStatement.executeUpdate();
            System.out.println("Socio insertado con PreparedStatement. Filas afectadas: " + filas);
        }
    }

    private static void insertarSocioStatement(Scanner scanner, Connection connection) throws SQLException {
        Socio socio = leerSocio(scanner);
        if (existeEmail(connection, socio.email())) {
            System.out.println("Ya existe un socio con ese email.");
            return;
        }

        String sql = "INSERT INTO socios (nombre, email, telefono) VALUES ('"
                + escaparSql(socio.nombre()) + "', '"
                + escaparSql(socio.email()) + "', '"
                + escaparSql(socio.telefono()) + "')";

        try (Statement statement = connection.createStatement()) {
            int filas = statement.executeUpdate(sql);
            System.out.println("Socio insertado con Statement. Filas afectadas: " + filas);
        }
    }

    private static Socio leerSocio(Scanner scanner) {
        String nombre = leerTexto(scanner, "Nombre: ");
        String email = leerTexto(scanner, "Email: ");
        String telefono = leerTexto(scanner, "Telefono: ");
        return new Socio(nombre, email, telefono);
    }

    private static boolean existeEmail(Connection connection, String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM socios WHERE email = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, email);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        }
    }

    private static void eliminarSocio(Connection connection, int idSocio) throws SQLException {
        if (!existeSocio(connection, idSocio)) {
            System.out.println("No existe ningun socio con id_socio = " + idSocio);
            return;
        }

        String sql = "DELETE FROM socios WHERE id_socio = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, idSocio);
            int filas = preparedStatement.executeUpdate();
            System.out.println("Socio eliminado. Filas afectadas: " + filas);
        }
    }

    private static boolean existeSocio(Connection connection, int idSocio) throws SQLException {
        String sql = "SELECT COUNT(*) FROM socios WHERE id_socio = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, idSocio);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        }
    }

    private static void actualizarTelefono(Scanner scanner, Connection connection) throws SQLException {
        int idSocio = leerEntero(scanner, "Id del socio: ");
        String telefono = leerTexto(scanner, "Nuevo telefono: ");

        if (!existeSocio(connection, idSocio)) {
            System.out.println("No existe ningun socio con id_socio = " + idSocio);
            return;
        }

        String sql = "UPDATE socios SET telefono = ? WHERE id_socio = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, telefono);
            preparedStatement.setInt(2, idSocio);
            int filas = preparedStatement.executeUpdate();
            System.out.println("Telefono actualizado. Filas afectadas: " + filas);
        }
    }

    private static void listarSocios(Connection connection) throws SQLException {
        String sql = "SELECT nombre, email FROM socios ORDER BY nombre";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            System.out.println();
            System.out.println("Socios registrados:");
            while (resultSet.next()) {
                System.out.println("- " + resultSet.getString("nombre") + " <" + resultSet.getString("email") + ">");
            }
        }
    }

    private static void mostrarPrestamosPorSocio(Connection connection, int idSocio) throws SQLException {
        if (!existeSocio(connection, idSocio)) {
            System.out.println("No existe ningun socio con id_socio = " + idSocio);
            return;
        }

        String sql = "{CALL prestamos_por_socio(?)}";
        try (CallableStatement callableStatement = connection.prepareCall(sql)) {
            callableStatement.setInt(1, idSocio);
            try (ResultSet resultSet = callableStatement.executeQuery()) {
                System.out.println();
                System.out.println("Prestamos del socio " + idSocio + ":");
                boolean hayPrestamos = false;
                while (resultSet.next()) {
                    hayPrestamos = true;
                    System.out.println("Prestamo " + resultSet.getInt("id_prestamo")
                            + " | Libro: " + resultSet.getString("libro")
                            + " | Fecha prestamo: " + resultSet.getDate("fecha_prestamo")
                            + " | Fecha devolucion: " + resultSet.getDate("fecha_devolucion"));
                }
                if (!hayPrestamos) {
                    System.out.println("Este socio no tiene prestamos registrados.");
                }
            }
        }
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero entero valido.");
            }
        }
    }

    private static String leerTexto(Scanner scanner, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isBlank()) {
                System.out.println("El campo no puede estar vacio.");
            }
        } while (texto.isBlank());
        return texto;
    }

    private static String escaparSql(String texto) {
        return texto.replace("'", "''");
    }

    private static void mostrarAyudaComandos() {
        System.out.println("Comandos disponibles:");
        System.out.println("  java Main insertar-prepared");
        System.out.println("  java Main insertar-statement");
        System.out.println("  java Main eliminar <id_socio>");
        System.out.println("  java Main actualizar-telefono");
        System.out.println("  java Main listar");
        System.out.println("  java Main prestamos [id_socio]");
    }

    private record Socio(String nombre, String email, String telefono) {
    }
}
