package bikeshop;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseInitializer {

    public static void initializeTables() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Tabela de Clientes
            String createCustomersTable = "CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id INTEGER PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "postcode TEXT," +
                    "telephone INTEGER" +
                    ")";

            // Tabela de Bicicletas
            String createBikesTable = "CREATE TABLE IF NOT EXISTS bikes (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "model TEXT NOT NULL," +
                    "brand TEXT NOT NULL," +
                    "available INTEGER DEFAULT 1" +
                    ")";
            // Tabela de Aluguéis
            String createHiresTable = "CREATE TABLE IF NOT EXISTS hires (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_id INTEGER NOT NULL," +
                    "bike_id INTEGER NOT NULL," +
                    "start_date DATETIME DEFAULT CURRENT_TIMESTAMP," +
                    "end_date DATETIME," +
                    "status TEXT DEFAULT 'active'," +
                    "FOREIGN KEY (customer_id) REFERENCES customers(id)," +
                    "FOREIGN KEY (bike_id) REFERENCES bikes(id)" +
                    ")";
            // Tabela de Pagamentos
            String createPaymentsTable = "CREATE TABLE IF NOT EXISTS payments (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "hire_id INTEGER NOT NULL," +
                    "amount REAL NOT NULL," +
                    "payment_date DATETIME DEFAULT CURRENT_TIMESTAMP," +
                    "status TEXT DEFAULT 'pending'," +
                    "FOREIGN KEY (hire_id) REFERENCES hires(id)" +
                    ")";
            stmt.execute(createCustomersTable);
            stmt.execute(createBikesTable);
            stmt.execute(createHiresTable);
            stmt.execute(createPaymentsTable);


            System.out.println("✓ Tabelas criadas com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

