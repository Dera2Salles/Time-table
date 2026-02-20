package com.timetable;

import com.timetable.controller.TimeTableController;
import com.timetable.database.Database;
import com.timetable.database.DatabaseFactory;
import com.timetable.view.ConsoleView;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printBanner();

        System.out.println("  Select database engine:");
        System.out.println("    [1] MySQL");
        System.out.println("    [2] PostgreSQL");
        System.out.print("  Your choice: ");
        String dbChoice = scanner.nextLine().trim();

        System.out.print("  DB Username : ");
        String username = scanner.nextLine().trim();

        System.out.print("  DB Password : ");
        String password = scanner.nextLine().trim();

        Database database;
        try {
            database = DatabaseFactory.getDatabase(
                dbChoice,
                username,
                password
            );
        } catch (IllegalArgumentException e) {
            System.out.println("\n  " + e.getMessage());
            System.out.println("  Application terminated.");
            return;
        }

        try {
            database.connect();
        } catch (SQLException e) {
            System.out.println("\n  Database connection failed:");
            System.out.println("     " + e.getMessage());
            System.out.println("\n  Troubleshooting tips:");
            if (dbChoice.equals("1")) {
                System.out.println(
                    "  • Ensure MySQL is running : sudo systemctl start mysqld"
                );
                System.out.println(
                    "  • Check credentials and that the user has CREATE rights."
                );
            } else {
                System.out.println(
                    "  • Ensure PostgreSQL is running : sudo systemctl start postgresql"
                );
                System.out.println(
                    "  • Make sure the database 'timetable_db' exists:"
                );
                System.out.println("      CREATE DATABASE timetable_db;");
            }
            System.out.println("\n  Application terminated.");
            return;
        }

        try {
            TimeTableController controller = new TimeTableController(database);
            ConsoleView view = new ConsoleView(controller);
            view.run();
        } finally {
            try {
                database.disconnect();
            } catch (SQLException e) {
                System.out.println(
                    "  ️ Warning: could not close DB connection: " +
                        e.getMessage()
                );
            }
        }
    }

    private static void printBanner() {
        System.out.println();
        System.out.println(
            "  ╔══════════════════════════════════════════════╗"
        );
        System.out.println("  ║          TIME TABLE APPLICATION        ║");
        System.out.println(
            "  ║          MVC + SOLID  |  MySQL / PgSQL        ║"
        );
        System.out.println(
            "  ╚══════════════════════════════════════════════╝"
        );
        System.out.println();
    }
}
