package com.example.studentcounter;

// Simple model class for one student record.
public class Student {
    private String id;
    private String name;
    private String section;

    public Student(String id, String name, String section) {
        this.id = id;
        this.name = name;
        this.section = section;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSection() { return section; }
}
