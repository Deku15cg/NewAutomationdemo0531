package com.tutorialninja;

public class main {
    public static void main(String[] args) {
        Student s=new Student();
        s
                .setName("Ram")
                .setAge(12)
                .setCity("Muzaffarpur");
        System.out.println(s.toString());

    }
    
}
