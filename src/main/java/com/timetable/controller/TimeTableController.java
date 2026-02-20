package com.timetable.controller;

import com.timetable.database.Database;
import com.timetable.model.TimeSlot;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class TimeTableController {

    private final Database database;

    public TimeTableController(Database database) {
        this.database = database;
    }

    public boolean addTimeSlot(
        String subject,
        String day,
        String startTime,
        String endTime,
        String room
    ) {
        if (!isValidInput(subject, day, startTime, endTime, room)) {
            System.out.println(
                "[Controller] Validation failed: all fields are required."
            );
            return false;
        }

        try {
            TimeSlot ts = new TimeSlot(
                subject.trim(),
                day.trim(),
                startTime.trim(),
                endTime.trim(),
                room.trim()
            );
            database.create(ts);
            return true;
        } catch (SQLException e) {
            System.out.println(
                "[Controller] Error adding time slot: " + e.getMessage()
            );
            return false;
        }
    }

    public List<TimeSlot> getAllTimeSlots() {
        try {
            return database.readAll();
        } catch (SQLException e) {
            System.out.println(
                "[Controller] Error fetching time slots: " + e.getMessage()
            );
            return Collections.emptyList();
        }
    }

    public boolean updateTimeSlot(
        int id,
        String subject,
        String day,
        String startTime,
        String endTime,
        String room
    ) {
        if (!isValidInput(subject, day, startTime, endTime, room)) {
            System.out.println(
                "[Controller] Validation failed: all fields are required."
            );
            return false;
        }

        try {
            TimeSlot ts = new TimeSlot(
                id,
                subject.trim(),
                day.trim(),
                startTime.trim(),
                endTime.trim(),
                room.trim()
            );
            database.update(ts);
            return true;
        } catch (SQLException e) {
            System.out.println(
                "[Controller] Error updating time slot: " + e.getMessage()
            );
            return false;
        }
    }

    /**
     * Deletes a TimeSlot by its ID.
     *
     * @return true if deletion was successful
     */
    public boolean deleteTimeSlot(int id) {
        try {
            database.delete(id);
            return true;
        } catch (SQLException e) {
            System.out.println(
                "[Controller] Error deleting time slot: " + e.getMessage()
            );
            return false;
        }
    }

    private boolean isValidInput(String... fields) {
        for (String f : fields) {
            if (f == null || f.isBlank()) return false;
        }
        return true;
    }
}
