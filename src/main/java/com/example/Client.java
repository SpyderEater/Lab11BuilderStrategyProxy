package com.example;

public class Client {
    private static int counter = 0;
    private final int id;
    private String name;
    private int age;
    private Gender gender;

    public Client(String name, int age, Gender gender) {
        this.id = counter++;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Gender getGender() { return gender; }
}
