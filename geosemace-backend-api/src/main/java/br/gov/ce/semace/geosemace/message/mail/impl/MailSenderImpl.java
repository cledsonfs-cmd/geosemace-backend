package br.gov.ce.semace.geosemace.message.mail.impl;

import br.gov.ce.semace.geosemace.message.mail.interfaces.MailSender;

import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class MailSenderImpl implements MailSender {
    private final JavaMailSender mailSender;

    @Override
    public void senderMail(String from, String email, String subject, String text) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper messageHelper = new MimeMessageHelper(mimeMessage, false, "UTF-8");
            messageHelper.setFrom(from);
            messageHelper.setTo(email);
            messageHelper.setSubject(subject);
            messageHelper.setText(text, true); // true = HTML habilitado
            mailSender.send(mimeMessage);
            log.info("E-mail enviado para: {}", email);
        } catch (Exception ex) {
            log.error("Erro ao enviar e-mail para {}: {}", email, ex.getMessage(), ex);
            throw new RuntimeException("Falha ao enviar e-mail", ex);
        }
    }
}


