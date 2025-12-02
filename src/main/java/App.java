import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        screen();
    }

    public static void screen() {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword(null);

        boolean running;
        while (running = true) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("What Do You Want To Do?\n" +
                    "  1) Display all products\n" +
                    "  2) Display all customers\n" +
                    "  3) Display All Categories\n" +
                    "  4) Exit");
            String input = scanner.nextLine();

            switch (input) {
                case "1" -> getAllProducts(dataSource);
                case "2" -> getAllCustomers(dataSource);
                case "3" -> allCategories(dataSource);
                case "4" -> {
                    running = false;
                    System.exit(0);
                }
            }
        }


    }

    public static void allCategories(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement stmnt = connection.prepareStatement("Select * From Categories" +
                    " Order by CategoryID");
            ResultSet set = stmnt.executeQuery();
            while (set.next()) {
                String CategoryID = set.getString("CategoryID");
                String CategoryName = set.getString("CategoryName");

                System.out.println("Category ID: " + CategoryID);
                System.out.println("Category Name: " + CategoryName);
                System.out.println("⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void getAllCustomers(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement("Select * From Customers" +
                     " Order BY Country");) {

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String CustomerID = resultSet.getString("CustomerID");
                    String CompanyName = resultSet.getString("CompanyName");
                    String ContactName = resultSet.getString("ContactName");
                    String ContactTitle = resultSet.getString("ContactTitle");
                    String Address = resultSet.getString("Address");
                    String City = resultSet.getString("City");
                    String Region = resultSet.getString("Region");
                    String PostalCode = resultSet.getString("PostalCode");
                    String Country = resultSet.getString("Country");
                    String Phone = resultSet.getString("Phone");
                    String Fax = resultSet.getString("Fax");

                    System.out.println(" Customer ID : " + CustomerID);
                    System.out.println(" Company Name: " + CompanyName);
                    System.out.println(" Contact Name : " + ContactName);
                    System.out.println(" Contact Title : " + ContactTitle);
                    System.out.println(" Address: " + Address);
                    System.out.println(" City : " + City);
                    System.out.println(" Region : " + Region);
                    System.out.println(" Postal Code : " + PostalCode);
                    System.out.println(" Country : " + Country);
                    System.out.println(" Phone : " + Phone);
                    System.out.println(" Fax : " + Fax);
                    System.out.println(" ⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯⎯");
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void getAllProducts(DataSource dataSource) {
        try (Connection connection = dataSource.getConnection()) {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM Products");
            ResultSet resultset = statement.executeQuery();

            while (resultset.next()) {
                int id = resultset.getInt("ProductID");
                String name = resultset.getString("ProductName");
                String SupplierID = resultset.getString("SupplierID");
                String CategoryID = resultset.getString("CategoryID");
                String QuantityPerUnit = resultset.getString("QuantityPerUnit");
                double price = resultset.getDouble("UnitPrice");
                int stock = resultset.getInt("UnitsInStock");
                int UnitsOnOrder = resultset.getInt("UnitsOnOrder");
                String ReorderLevel = resultset.getString("ReorderLevel");
                String Discontinued = resultset.getString("Discontinued");

                System.out.println("Product ID: " + id +
                        "\nName: " + name +
                        "\nSupplier ID: " + SupplierID +
                        "\nCategory ID: " + CategoryID +
                        "\nQuantity Per Unit: " + QuantityPerUnit +
                        "\nPrice: " + price +
                        "\nStock: " + stock +
                        "\nUnitsOnOrder: " + UnitsOnOrder +
                        "\nReorderLevel: " + ReorderLevel +
                        "\nDiscontinued: " + Discontinued +
                        "\n" +
                        "\n---------------------");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
