package com.umg.agenda.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    // Opción para instancia predeterminada:
    private static final String URL =
        "jdbc:sqlserver://DESKTOP-QVO2VV2;databaseName=Registro;encrypt=true;trustServerCertificate=true";

    // Si fuera SQLEXPRESS, usa esta (y comenta la otra):
    // private static final String URL =
    //     "jdbc:sqlserver://DESKTOP-QVO2VV2\\SQLEXPRESS;databaseName=Agenda2;encrypt=true;trustServerCertificate=true";

    private static final String USER = "sa";
    private static final String PASS = "Dubuisson911";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

