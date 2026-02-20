package com.timetable.database;

import com.timetable.model.TimeSlot;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PostgreSqlDatabase – Concrete implementation for PostgreSQL.
 *
 * SOLID:
 *  - OCP: Extends Database without modifying it.
 *  - LSP: Fully substitutable for MySqlDatabase via the Database reference.
 *
 * Note: Assumes the database and schema already exist.
 * Run once manually or via migration:
 *   CREATE DATABASE timetable_db;
 */
public class PostgreSqlDatabase extends Database {

    private static final String DRIVER = "org.postgresql.Driver";

    private final String host;
    private final int    port;
    private final String schema;


    public PostgreSqlDatabase(String username, String password) {
        this(username, password, "localhost", 5432, "timetable_db");
    }

    public PostgreSqlDatabase(String username, String password,
                               String host, int port, String schema) {
        super(username, password);
        this.host   = host;
        this.port   = port;
        this.schema = schema;
    }


    @Override
    protected String getDriver() {
        return DRIVER;
    }

    @Override
    protected String getUrl() {
        return String.format("jdbc:postgresql://%s:%d/%s", host, port, schema);
    }


    @Override
    protected void onConnected() throws SQLException {
        createTablesIfNotExist();
    }

    private void createTablesIfNotExist() throws SQLException {
        String createSubjects =
            "CREATE TABLE IF NOT EXISTS subjects ("
            + "  id   SERIAL PRIMARY KEY,"
            + "  name VARCHAR(100) NOT NULL"
            + ")";

        String createTimeSlots =
            "CREATE TABLE IF NOT EXISTS time_slots ("
            + "  id         SERIAL PRIMARY KEY,"
            + "  subject    VARCHAR(100) NOT NULL,"
            + "  day        VARCHAR(20)  NOT NULL,"
            + "  start_time VARCHAR(10)  NOT NULL,"
            + "  end_time   VARCHAR(10)  NOT NULL,"
            + "  room       VARCHAR(50)  NOT NULL"
            + ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createSubjects);
            stmt.execute(createTimeSlots);
            System.out.println("[PostgreSQL] Tables 'subjects' and 'time_slots' are ready.");
        }
    }


    @Override
    public void create(TimeSlot ts) throws SQLException {
        String sql = "INSERT INTO time_slots (subject, day, start_time, end_time, room) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, ts.getSubject());
            ps.setString(2, ts.getDay());
            ps.setString(3, ts.getStartTime());
            ps.setString(4, ts.getEndTime());
            ps.setString(5, ts.getRoom());
            ps.executeUpdate();
            System.out.println("[PostgreSQL] TimeSlot inserted successfully.");
        }
    }


    @Override
    public List<TimeSlot> readAll() throws SQLException {
        List<TimeSlot> list = new ArrayList<>();
        String sql = "SELECT id, subject, day, start_time, end_time, room "
                   + "FROM time_slots ORDER BY day, start_time";

        try (Statement stmt = connection.createStatement();
             ResultSet  rs   = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new TimeSlot(
                    rs.getInt("id"),
                    rs.getString("subject"),
                    rs.getString("day"),
                    rs.getString("start_time"),
                    rs.getString("end_time"),
                    rs.getString("room")
                ));
            }
        }
        return list;
    }


    @Override
    public void update(TimeSlot ts) throws SQLException {
        String sql = "UPDATE time_slots "
                   + "SET subject=?, day=?, start_time=?, end_time=?, room=? "
                   + "WHERE id=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, ts.getSubject());
            ps.setString(2, ts.getDay());
            ps.setString(3, ts.getStartTime());
            ps.setString(4, ts.getEndTime());
            ps.setString(5, ts.getRoom());
            ps.setInt(6, ts.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("[PostgreSQL] No TimeSlot found with id=" + ts.getId());
            } else {
                System.out.println("[PostgreSQL] TimeSlot id=" + ts.getId() + " updated.");
            }
        }
    }


    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM time_slots WHERE id=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("[PostgreSQL] No TimeSlot found with id=" + id);
            } else {
                System.out.println("[PostgreSQL] TimeSlot id=" + id + " deleted.");
            }
        }
    }
}
