package com.Ankita.LoginSystem.model;

public class Student {

    private int ID;
    private String name;
    private int marks;

    public Student(int ID, String name, int marks) {
        this.ID = ID;
        this.name = name;
        this.marks = marks;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "ID=" + ID +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}
