package com.timetable.interfaces;

import java.sql.SQLException;

public interface Connectable {
    void connect() throws SQLException;

    void disconnect() throws SQLException;
}
