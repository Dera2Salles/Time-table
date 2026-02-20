package com.timetable.model;

/**
 * Subject Model – represents an academic subject.
 */
public class Subject {

    private int    id;
    private String name;

    public Subject() {}

    public Subject(int id, String name) {
        this.id   = id;
        this.name = name;
    }

    public int    getId()             { return id; }
    public void   setId(int id)       { this.id = id; }

    public String getName()           { return name; }
    public void   setName(String n)   { this.name = n; }

    @Override
    public String toString() {
        return String.format("Subject[id=%d, name='%s']", id, name);
    }
}
