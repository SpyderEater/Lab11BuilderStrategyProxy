package com.example;
import java.util.HashMap;
import java.util.Map;

public class SimpleMailSender implements MailSender {
    private Map<Integer, LetterStrategy> strategies = new HashMap<>();

    public void registerStrategy(int mailCode, LetterStrategy strategy) {
        strategies.put(mailCode, strategy);
    }

    @Override
    public void sendMail(MailInfo mailInfo) {
        LetterStrategy strategy = strategies.get(mailInfo.getMailCode());
        if (strategy != null) {
            String text = strategy.generateText(mailInfo.getClient());
            System.out.println("Sending mail: " + text);
        } else {
            System.out.println("No strategy for mailCode: " + mailInfo.getMailCode());
        }
    }
}
