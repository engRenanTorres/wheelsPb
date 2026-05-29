package bikeshop;
import java.sql.*;
public class DatabaseConnection {
    private static Connection connection;
    /**
     * Obtém a conexão com o banco de dados SQLite in-memory
     * @return Connection object
     * @throws SQLException se ocorrer erro na conexão
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            // URL para banco de dados in-memory
//            String url = "jdbc:sqlite:memory:";
            // Mude de "memory:" para um arquivo real
            String url = "jdbc:sqlite:wheels_database.db";  // ← Arquivo no disco
            connection = DriverManager.getConnection(url);
        }
        return connection;
    }
    /**
     * Fecha a conexão com o banco de dados
     * @throws SQLException se ocorrer erro ao fechar
     */
    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}

