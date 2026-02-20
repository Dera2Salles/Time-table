package com.timetable.database;

public class DatabaseFactory {

    private DatabaseFactory() {}

    public static Database getDatabase(
        String choice,
        String username,
        String password
    ) {
        return switch (choice.trim()) {
            case "1" -> new MySqlDatabase(username, password);
            case "2" -> new PostgreSqlDatabase(username, password);
            default -> throw new IllegalArgumentException(
                "Invalid choice '" +
                    choice +
                    "'. Please enter 1 (MySQL) or 2 (PostgreSQL)."
            );
        };
    }
}
