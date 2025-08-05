package com.example.myapplication_prueba;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import android.util.Log;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SuppressLint("NewApi")
public class MyJDBC {

    Connection con;
    String uname, pass, ip, port, database;

    public Connection obtenerConexion() {

        ip = "192.168.0.32";
        port = "3306";
        database = "Test";
        uname = "root";
        pass = "Eecf#0819";

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        Connection connection = null;
        String ConnectionURL;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Cambiado
            ConnectionURL = "jdbc:mysql://" + ip + ":" + port + "/" + database +
                    "?useSSL=false&serverTimezone=UTC"; // Cambiado
            connection = DriverManager.getConnection(ConnectionURL, uname, pass);
        } catch (SQLException ex) {
            Log.e("SQL Error", ex.getMessage());
        } catch (ClassNotFoundException e) {
            Log.e("Driver Error", "MySQL JDBC driver not found");
        }

        return connection;
    }
}
