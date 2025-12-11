package com.example;

public class GiftLetterStrategy implements LetterStrategy {
    @Override
    public String generateText(Client client) {
        return "Dear " + client.getName() + ", you have received a gift!";
    }
}
