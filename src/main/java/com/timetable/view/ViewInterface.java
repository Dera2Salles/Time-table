package com.timetable.view;

import com.timetable.model.TimeSlot;

import java.util.List;

/**
 * ViewInterface – Contract for all views in the MVC pattern.
 *
 * SOLID – ISP: separated from controller/model concerns.
 */
public interface ViewInterface {

    /** Display the main application menu. */
    void showMenu();

    /**
     * Display a formatted list of time slots.
     *
     * @param slots the list to display
     */
    void showTimeSlots(List<TimeSlot> slots);

    /**
     * Display a simple informational or error message to the user.
     *
     * @param message the text to display
     */
    void showMessage(String message);
}
