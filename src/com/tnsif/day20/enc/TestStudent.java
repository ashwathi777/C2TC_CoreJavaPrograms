package com.tnsif.day20.enc;

public class TestStudent {
    public static void main(String[] args) {
        Student s = new Student();
        s.setId(101);
        s.setName("Ash");
        s.setCourse("Java Programming");

        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Course: " + s.getCourse());
    }
}

