package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("This application needs a Username and Password to run!");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("  1) Display all products");
            System.out.println("  2) Display all customers");
            System.out.println("  0) Exit");
            System.out.print("Select an option: ");


            if (!scanner.hasNextInt()) {
                System.out.println("\nInvalid input.");
                scanner.nextLine();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> displayProducts(username, password);
                case 2 -> displayCustomers(username, password);
                case 0 -> System.out.println("\nExiting application.");
                default -> System.out.println("\nInvalid input.");
            }
        }

        scanner.close();
    }

    public static void displayProducts (String username, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password);

            String query = """
                    SELECT ProductID, ProductName, UnitPrice, UnitsInStock
                    FROM Products;
                    """;

            preparedStatement = connection.prepareStatement(query);

            resultSet = preparedStatement.executeQuery();

            System.out.printf("%n%-2s | %-35s | %6s | %5s%n", "Id", "Name", "Price", "Stock");
            System.out.println("-".repeat(57));

            while (resultSet.next()) {
                int id = resultSet.getInt("ProductID");
                String name = resultSet.getString("ProductName");
                double price = resultSet.getDouble("UnitPrice");
                int stock = resultSet.getInt("UnitsInStock");

                System.out.printf("%-2d | %-35s | %6.2f | %5d%n", id, name, price, stock);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    public static void displayCustomers (String username, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/northwind",
                    username,
                    password);

            String query = """
                    SELECT ContactName, CompanyName, City, Country, Phone
                    FROM Customers
                    ORDER BY Country;
                    """;

            preparedStatement = connection.prepareStatement(query);

            resultSet = preparedStatement.executeQuery();

            System.out.printf("%n%-30s | %-40s | %-20s | %-15s | %25s%n",
                    "Contact Name", "Company Name", "City", "Country", "Phone");
            System.out.println("-".repeat(142));

            while (resultSet.next()) {
                String contact = resultSet.getString(1);
                String company = resultSet.getString(2);
                String city = resultSet.getString(3);
                String country = resultSet.getString(4);
                String phone = resultSet.getString(5);

                System.out.printf("%-30s | %-40s | %-20s | %-15s | %25s%n",
                        contact, company, city, country, phone);
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}