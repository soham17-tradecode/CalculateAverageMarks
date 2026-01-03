package com.Average.Average.model;

public class Students {

    private int id;
    private String name;
    private int marks;

    Students(int id, String name ,int marks)
    {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName (String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}
