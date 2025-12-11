package com.example;

public class MailInfo {
    private Client client;
    private int mailCode;

    public MailInfo(Client client, int mailCode) {
        this.client = client;
        this.mailCode = mailCode;
    }

    public Client getClient() { return client; }
    public int getMailCode() { return mailCode; }
}
