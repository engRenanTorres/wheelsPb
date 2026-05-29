package bikeshop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerDAO {
    /**
     * Insere um novo cliente no banco de dados
     */
    public void insert(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (customer_id, name, postcode, telephone) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customer.getCustomerNumber());
            pstmt.setString(2, customer.getName());
            pstmt.setString(3, customer.getPostcode());
            pstmt.executeUpdate();
        }

    }

    public Customer findByCustomerNumber(int customerNumber) throws SQLException {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerNumber);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String postcode = rs.getString("postcode");
                int telephone = rs.getInt("telephone");
                return new Customer(name, postcode, telephone);
            }
        }
        return null;
    }
    public void delete(int customerNumber) throws SQLException {
        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, customerNumber);
            pstmt.executeUpdate();
        }
    }
    public List<Customer> findAll() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                String postcode = rs.getString("postcode");
                int telephone = rs.getInt("telephone");
                customers.add(new Customer(name, postcode, telephone));
            }
        }
        return customers;
    }
    public void update(int customerNumber, Customer customer) throws SQLException {
        String sql = "UPDATE customers SET name = ?, postcode = ?, telephone = ? WHERE customer_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getPostcode());
            pstmt.setInt(3, customer.getCustomerNumber());
            pstmt.setInt(4, customerNumber);
            pstmt.executeUpdate();
        }
    }

}

