package com.project.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {

    private static final String URL = "jdbc:postgresql://localhost:5432/j2ee_pro";
    private static final String USER = "postgres";
    private static final String PASS = "root";

    private static final int MAX_CONNECTIONS = 10;

    private static final List<Connection> available = new ArrayList<>();
    private static final List<Connection> inUse = new ArrayList<>();

    static {
        try {
            Class.forName("org.postgresql.Driver");

            for (int i = 0; i < MAX_CONNECTIONS; i++) {
                available.add(DriverManager.getConnection(URL, USER, PASS));
            }

            System.out.println("Connection Pool Initialized: " + MAX_CONNECTIONS + " connections.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- GET CONNECTION ----------
    public synchronized static Connection getConnection() throws Exception {

        if (available.isEmpty()) {
            throw new Exception("All connections in use!");
        }

        Connection con = available.remove(0);
        inUse.add(con);
        return con;
    }

    // ---------- RELEASE CONNECTION ----------
    public synchronized static void releaseConnection(Connection con) {

        if (con != null) {
            inUse.remove(con);
            available.add(con);
        }
    }
}
