package org.example.projekat.repositories;

import java.sql.*;
import java.util.Optional;

abstract public class MySqlAbstractRep {
    public MySqlAbstractRep() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    protected Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://" + this.getHost() + ":" + this.getPort() + "/" + this.getDatabaseName(), this.getUsername(), this.getPassword());

        } catch (SQLException e) {
            e.printStackTrace(); // DODAJ OVO
            throw new RuntimeException("Greška prilikom konekcije na bazu", e);
        }
    }

    protected String getHost() {
        return "localhost";
    }

    protected int getPort() {
        return 3306;
    }

    protected String getDatabaseName() {
        return "schema_name";
    }

    protected String getUsername() {
        return "root";
    }

    protected String getPassword() {
        return "root";
    }

    protected void closeStatement(Statement stmt) {
        try {
            Optional.of(stmt).get().close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    protected void closeResultSet(ResultSet rs) {
        try {
            Optional.of(rs).get().close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    protected void closeConnection(Connection conn) {
        try {
            Optional.of(conn).get().close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
