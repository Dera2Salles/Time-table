package com.timetable.database;

import com.timetable.interfaces.CRUDable;
import com.timetable.interfaces.Connectable;
import com.timetable.model.TimeSlot;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public abstract class Database implements Connectable, CRUDable<TimeSlot> {

    protected Connection connection;

    protected final String username;
    protected final String password;

    protected Database(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * @return the full JDBC URL for this database engine
     */
    protected abstract String getUrl();

    /**
     * @return the fully qualified JDBC driver class name
     */
    protected abstract String getDriver();

    /**
     * Hook called after a successful connection.
     * Subclasses can override to e.g. create tables (Template Method Pattern).
     *
     * @throws SQLException if the post-connect setup fails
     */
    protected void onConnected() throws SQLException {}

    /**
     * Loads the JDBC driver, opens a connection, and calls {@link #onConnected()}.
     */
    @Override
    public void connect() throws SQLException {
        try {
            Class.forName(getDriver());
            connection = DriverManager.getConnection(
                getUrl(),
                username,
                password
            );
            System.out.println(
                "[DB] Connected successfully using " +
                    this.getClass().getSimpleName() +
                    "."
            );
            onConnected();
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "[DB] JDBC driver not found: " +
                    getDriver() +
                    ". " +
                    "Make sure the driver JAR is on the classpath.",
                e
            );
        }
    }

    /**
     * Closes the active connection if it is open.
     */
    @Override
    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            System.out.println("[DB] Connection closed.");
        }
    }

    @Override
    public abstract void create(TimeSlot entity) throws SQLException;

    @Override
    public abstract List<TimeSlot> readAll() throws SQLException;

    @Override
    public abstract void update(TimeSlot entity) throws SQLException;

    @Override
    public abstract void delete(int id) throws SQLException;

    /**
     * @return true if a live connection exists
     */
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
