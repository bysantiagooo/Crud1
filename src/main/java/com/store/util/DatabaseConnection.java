package com.store.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "store_db";
    private static final String USER = "root";
    private static final String PASSWORD = "vacatoro";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";


    private static final String DB_URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE;

    private static Connection connection = null;


    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {

                Class.forName(DRIVER);


                connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);

            } catch (ClassNotFoundException e) {
                System.err.println("Error: Driver de MySQL no encontrado.");
                e.printStackTrace();
                throw new SQLException("Driver no encontrado", e);
            } catch (SQLException e) {
                System.err.println("Error al conectar con la base de datos.");
                e.printStackTrace();
                throw e;
            }
        }
        return connection;
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            connection = null;
            System.out.println("Conexión finalizada");
        }
    }
}
