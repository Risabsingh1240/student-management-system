package com.student;

public class Student{

    //properties
    private int id;
    private String name;
    private String email;
    private String course;
    private int year;
    private double marks;

    //constructor
    public Student(int id,String name,String email,String course,int year,double marks){
        this.id=id;
        this.name=name;
        this.email=email;
        this.course=course;
        this.year=year;
        this.marks=marks;
    }

    //getters
    public int getId(){return id;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getCourse(){return course;}
    public int getYear(){return year;}
    public double getMarks(){return marks;}

    //setters
    public void setMarks(double marks){this.marks=marks;}
    public void setYear(int year){this.year=year;}
    
    //display
    public String toString(){
        return id+"|"+name+"|"+email+"!"+course+"|+Year:"+year+"| Marks:"+marks;
    }
}