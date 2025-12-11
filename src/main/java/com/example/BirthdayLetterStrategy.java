package com.example;

public class BirthdayLetterStrategy implements LetterStrategy {
    @Override
    public String generateText(Client client) {
        return "Happy Birthday, " + client.getName() + "!";
    }
}
