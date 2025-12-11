package com.example;
import java.util.ArrayList;
import java.util.List;

public class MailBox {
    private List<MailInfo> infos = new ArrayList<>();
    private MailSender sender;

    public MailBox(MailSender sender) {
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        infos.add(info);
    }

    public void sendAll() {
        for (MailInfo info : infos) {
            sender.sendMail(info);
        }
        infos.clear();
    }
}
