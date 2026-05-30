package com.tutorialninja;

public class Student {
    private String Name;
    private int age;
    private String city;

    public Student setName(String Name) {
        this.Name=Name;
        return this;
    }

    public Student setAge(int age) {
        this.age = age;
        return this;
    }

    public Student setCity(String city) {
        this.city = city;
        return this;
    }
 public String toString(){
        return "Student{" +
             "Name='" + Name + '\'' +
             ", age=" + age +
             ", city='" + city + '\'' +
             '}';
 }

 }


