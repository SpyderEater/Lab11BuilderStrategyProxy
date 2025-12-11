package com.example;

public class User {
    private String name;
    private int age;
    private Gender gender;
    private double weight;
    private double height;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.weight = builder.weight;
        this.height = builder.height;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public Gender getGender() { return gender; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String name;
        private int age;
        private Gender gender;
        private double weight;
        private double height;

        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder age(int age) {
            this.age = age;
            return this;
        }
        public Builder gender(Gender gender) {
            this.gender = gender;
            return this;
        }
        public Builder weight(double weight) {
            this.weight = weight;
            return this;
        }
        public Builder height(double height) {
            this.height = height;
            return this;
        }
        public User build() {
            return new User(this);
        }
    }
}
