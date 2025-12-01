import java.sql.*;

public class App {
    public static void main(String[] args) throws Exception {
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", "root", null);
        PreparedStatement statement = connection.prepareStatement("SELECT ProductID,ProductName,UnitPrice,UnitsInStock  FROM Products" +
                "WHERE UnitPrice > 20");
        ResultSet resultset = statement.executeQuery();

        while (resultset.next()) {
            int id = resultset.getInt("ProductID");
            String name = resultset.getString("ProductName");
            double price = resultset.getDouble("UnitPrice");
            int stock = resultset.getInt("UnitsInStock");
            System.out.println("Product ID: "+ id + "\nName: " + name + "\nPrice: " + price + "\nStock: " + stock + "\n" + "\n---------------------");
        }

        resultset.close();
        statement.close();
        connection.close();
    }
}
