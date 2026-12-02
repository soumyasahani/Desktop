package com.demo;

public class Student {
    private int id;
    private String name;
    private String rollNumber;
    private int marks;

    public Student(int id, String name, String rollNumber, int marks) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public double getPercentage() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 40) {
            return "D";
        } else {
            return "F";
        }
    }
}