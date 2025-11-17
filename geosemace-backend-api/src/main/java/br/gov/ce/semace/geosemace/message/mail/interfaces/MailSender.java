package br.gov.ce.semace.geosemace.message.mail.interfaces;

public interface MailSender {
    void senderMail(String from, String email, String subject, String text);
}
