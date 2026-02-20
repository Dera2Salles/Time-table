package com.timetable.model;

/**
 * TimeSlot Model – Single Responsibility Principle (SRP).
 * Represents one scheduled class in the timetable.
 */
public class TimeSlot {

    private int    id;
    private String subject;
    private String day;        
    private String startTime;  
    private String endTime;    
    private String room;       


    public TimeSlot() {}

    public TimeSlot(String subject, String day, String startTime, String endTime, String room) {
        this.subject   = subject;
        this.day       = day;
        this.startTime = startTime;
        this.endTime   = endTime;
        this.room      = room;
    }

    public TimeSlot(int id, String subject, String day, String startTime, String endTime, String room) {
        this.id        = id;
        this.subject   = subject;
        this.day       = day;
        this.startTime = startTime;
        this.endTime   = endTime;
        this.room      = room;
    }


    public int getId()                { return id; }
    public void setId(int id)         { this.id = id; }

    public String getSubject()              { return subject; }
    public void   setSubject(String s)      { this.subject = s; }

    public String getDay()                  { return day; }
    public void   setDay(String d)          { this.day = d; }

    public String getStartTime()            { return startTime; }
    public void   setStartTime(String t)    { this.startTime = t; }

    public String getEndTime()              { return endTime; }
    public void   setEndTime(String t)      { this.endTime = t; }

    public String getRoom()                 { return room; }
    public void   setRoom(String r)         { this.room = r; }


    @Override
    public String toString() {
        return String.format(
            "ID=%-3d | %-20s | %-12s | %5s → %5s | Room: %s",
            id, subject, day, startTime, endTime, room
        );
    }
}
