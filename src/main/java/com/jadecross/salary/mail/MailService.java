package com.jadecross.salary.mail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import java.text.DecimalFormat;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

//    @Async
    public void sendHtmlEmail(String to, String subject, String htmlContent) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlContent, true); // 두 번째 인자를 true로 설정하여 HTML 형식임을 명시합니다.

        try {
            mailSender.send(message);
            System.out.println("HTML Email sent successfully to " + to);
        } catch (Exception e) {
            System.err.println("Failed to send HTML email: " + e.getMessage());
        }
    }

    /***
     * 문자열로 된 숫자를 3자리마다 comma 를 찍어주는 메서드
     * @param numberString
     * @return
     */
    public String formatNumberWithCommas(String numberString) {
        try {
            // 1. 문자열을 double 타입으로 변환 (소수점 처리를 위해)
            double number = Double.parseDouble(numberString);

            // 2. 소수점을 제거하고 정수 부분만 포맷팅하는 패턴을 사용합니다.
            //    패턴 "#,###"는 정수 부분만 처리합니다.
            DecimalFormat formatter = new DecimalFormat("#,###");

            // 3. 숫자를 패턴에 맞춰 포맷팅하여 문자열로 반환합니다.
            return formatter.format(number);

        } catch (NumberFormatException e) {
            // 문자열이 유효한 숫자가 아닐 경우 예외 처리
            System.err.println("잘못된 숫자 형식입니다: " + e.getMessage());
            return numberString; // 또는 null, 빈 문자열 등을 반환
        }
    }
}