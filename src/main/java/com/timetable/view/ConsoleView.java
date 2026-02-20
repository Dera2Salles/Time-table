package com.timetable.view;

import com.timetable.controller.TimeTableController;
import com.timetable.model.TimeSlot;
import java.util.List;
import java.util.Scanner;

public class ConsoleView implements ViewInterface {

    private final TimeTableController controller;
    private final Scanner scanner;

    private static final String SEPARATOR =
        "═══════════════════════════════════════════════════════════════";

    public ConsoleView(TimeTableController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void showMenu() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("          TIME TABLE APPLICATION  ");
        System.out.println(SEPARATOR);
        System.out.println("  1.  Add Time Slot");
        System.out.println("  2.  View All Time Slots");
        System.out.println("  3. ️   Update Time Slot");
        System.out.println("  4. ️   Delete Time Slot");
        System.out.println("  0.  Exit");
        System.out.println(SEPARATOR);
        System.out.print("  Your choice: ");
    }

    @Override
    public void showTimeSlots(List<TimeSlot> slots) {
        System.out.println("\n" + SEPARATOR);
        System.out.printf(
            "  %-4s %-22s %-14s %-8s %-8s %s%n",
            "ID",
            "Subject",
            "Day",
            "Start",
            "End",
            "Room"
        );
        System.out.println(SEPARATOR);

        if (slots.isEmpty()) {
            System.out.println("  (No time slots found.)");
        } else {
            for (TimeSlot ts : slots) {
                System.out.printf(
                    "  %-4d %-22s %-14s %-8s %-8s %s%n",
                    ts.getId(),
                    ts.getSubject(),
                    ts.getDay(),
                    ts.getStartTime(),
                    ts.getEndTime(),
                    ts.getRoom()
                );
            }
        }
        System.out.println(SEPARATOR);
    }

    @Override
    public void showMessage(String message) {
        System.out.println("\n   " + message);
    }

    /**
     * Starts the interactive console loop.
     */
    public void run() {
        boolean running = true;

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAdd();
                case "2" -> handleList();
                case "3" -> handleUpdate();
                case "4" -> handleDelete();
                case "0" -> {
                    showMessage("Goodbye! Have a great day ");
                    running = false;
                }
                default -> showMessage("Invalid option. Please choose 0-4.");
            }
        }
    }

    private void handleAdd() {
        System.out.println("\n  ── Add New Time Slot ──");
        System.out.print("  Subject   : ");
        String subject = scanner.nextLine();
        System.out.print("  Day       : ");
        String day = scanner.nextLine();
        System.out.print("  Start Time: ");
        String startTime = scanner.nextLine();
        System.out.print("  End Time  : ");
        String endTime = scanner.nextLine();
        System.out.print("  Room      : ");
        String room = scanner.nextLine();

        boolean ok = controller.addTimeSlot(
            subject,
            day,
            startTime,
            endTime,
            room
        );
        showMessage(
            ok ? "Time slot added successfully!" : "Failed to add time slot."
        );
    }

    private void handleList() {
        List<TimeSlot> slots = controller.getAllTimeSlots();
        showTimeSlots(slots);
    }

    private void handleUpdate() {
        System.out.println("\n  ── Update Time Slot ──");
        System.out.print("  Enter ID to update: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            showMessage("Invalid ID. Please enter a numeric value.");
            return;
        }

        System.out.print("  New Subject   : ");
        String subject = scanner.nextLine();
        System.out.print("  New Day       : ");
        String day = scanner.nextLine();
        System.out.print("  New Start Time: ");
        String startTime = scanner.nextLine();
        System.out.print("  New End Time  : ");
        String endTime = scanner.nextLine();
        System.out.print("  New Room      : ");
        String room = scanner.nextLine();

        boolean ok = controller.updateTimeSlot(
            id,
            subject,
            day,
            startTime,
            endTime,
            room
        );
        showMessage(ok ? "Time slot updated!" : "Failed to update time slot.");
    }

    private void handleDelete() {
        System.out.println("\n  ── Delete Time Slot ──");
        System.out.print("  Enter ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            showMessage("Invalid ID. Please enter a numeric value.");
            return;
        }

        System.out.print("  Are you sure? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (!confirm.equals("y")) {
            showMessage("Deletion cancelled.");
            return;
        }

        boolean ok = controller.deleteTimeSlot(id);
        showMessage(ok ? "Time slot deleted!" : "Failed to delete time slot.");
    }
}
