package com.jadecross.salary.mail;

import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class MailController {
    @Autowired
    private MailService mailService;

    @PostMapping("/sendmail")
    public String sendMail(@RequestBody SalaryVO salaryVO) {
        String retValue = "";

        //LocalDate currentDate = LocalDate.now();
        LocalDate aMonthAgoDate = LocalDate.now().minusMonths(1);

        // 메일 Title
        StringBuffer sbTitle = new StringBuffer();
        sbTitle.append("[제이드크로스] 회계 - 급여명세서 (");
        sbTitle.append(aMonthAgoDate.getYear()).append("년").append(" ").append(aMonthAgoDate.getMonthValue()).append("월 ");
        sbTitle.append(salaryVO.성명).append(" ");
        sbTitle.append(salaryVO.직책).append(")");

        // 메일 Body
        StringBuffer sbBody = new StringBuffer();
        sbBody.append("<div class=\"gmail_default\" style=\"color:rgb(0,0,0)\"><font face=\"arial, sans-serif\">귀하의 노고에 감사드립니다.</font></div>");
        sbBody.append("<br>");
        sbBody.append("<div class=\"gmail_default\" style=\"color:rgb(0,0,0)\"><font face=\"arial, sans-serif\">");
        sbBody.append(aMonthAgoDate.getYear()).append("년 ").append(aMonthAgoDate.getMonthValue()).append("월  급여명세서를 보내드립니다.</font></div>");

        // 월급 테이블
        sbBody.append("<br>");
        sbBody.append("<div class=\"gmail_default\" style=\"color:rgb(0,0,0)\"><table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"1613\" style=\"border-collapse:collapse;width:1213pt\">\n" +
                "\n" +
                " <colgroup><col width=\"36\" style=\"width:27pt\">\n" +
                " <col width=\"89\" style=\"width:67pt\">\n" +
                " <col width=\"68\" style=\"width:51pt\">\n" +
                " <col width=\"88\" style=\"width:66pt\">\n" +
                " <col width=\"79\" style=\"width:59pt\">\n" +
                " <col width=\"76\" style=\"width:57pt\">\n" +
                " <col width=\"89\" style=\"width:67pt\">\n" +
                " <col width=\"101\" style=\"width:76pt\">\n" +
                " <col width=\"83\" style=\"width:62pt\">\n" +
                " <col width=\"76\" style=\"width:57pt\">\n" +
                " <col width=\"74\" style=\"width:56pt\">\n" +
                " <col width=\"90\" span=\"3\" style=\"width:68pt\">\n" +
                " <col width=\"78\" style=\"width:59pt\">\n" +
                " <col width=\"77\" style=\"width:58pt\">\n" +
                " <col width=\"80\" style=\"width:60pt\">\n" +
                " <col width=\"77\" style=\"width:58pt\">\n" +
                " <col width=\"81\" style=\"width:61pt\">\n" +
                " <col width=\"91\" style=\"width:68pt\">\n" +
                " </colgroup><tbody><tr height=\"18\" style=\"height:13.5pt\">\n" +
                "  <td colspan=\"3\" height=\"18\" width=\"193\" style=\"border-width:0.5pt;border-style:solid;border-color:windowtext black windowtext windowtext;height:13.5pt;width:145pt;color:windowtext;font-weight:700;text-align:center;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">인적 사항</font></td>\n" +
                "  <td colspan=\"4\" width=\"332\" style=\"border-right:0.5pt solid black;border-left:none;width:249pt;color:windowtext;font-weight:700;text-align:center;border-top:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">기본급여 및 제수당</font></td>\n" +
                "  <td rowspan=\"2\" width=\"101\" style=\"border-width:0.5pt;border-style:solid;border-color:windowtext windowtext black;width:76pt;color:windowtext;text-align:center;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">지급액계</font></td>\n" +
                "  <td colspan=\"10\" width=\"815\" style=\"border-right:0.5pt solid black;border-left:none;width:614pt;color:windowtext;font-weight:700;text-align:center;border-top:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">공제 항목</font></td>\n" +
                "  <td rowspan=\"2\" width=\"81\" style=\"width:61pt;color:windowtext;text-align:center;border:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">공제합계</font></td>\n" +
                "  <td rowspan=\"2\" width=\"91\" style=\"width:68pt;color:windowtext;text-align:center;border:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">차인지급액</font></td>\n" +
                " </tr>\n" +
                " <tr height=\"18\" style=\"height:13.5pt\">\n" +
                "  <td height=\"18\" style=\"height:13.5pt;border-top:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;border-left:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">코드</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">입사일자</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">성명</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">기 본 급</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">성과급</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">인센티브</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">식대보조</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">국민연금</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">건강보험</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">고용보험</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">장기요양보험</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">건강보험정산</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">요양보험정산</font></td>\n" +
                "  <td width=\"78\" style=\"border-top:none;border-left:none;width:59pt;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">소\n" +
                "  득 세</font></td>\n" +
                "  <td width=\"77\" style=\"border-top:none;border-left:none;width:58pt;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">소득세정산</font></td>\n" +
                "  <td width=\"80\" style=\"border-top:none;border-left:none;width:60pt;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">지방소득세</font></td>\n" +
                "  <td width=\"77\" style=\"border-top:none;border-left:none;width:58pt;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(218,238,243);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">지방세정산</font></td>\n" +
                " </tr>\n" +
                " <tr height=\"18\" style=\"height:13.5pt\">\n" +
                "  <td height=\"18\" style=\"height:13.5pt;border-top:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;border-left:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + salaryVO.코드 + "</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + salaryVO.입사일자 + "</font></td>\n" +
                "  <td style=\"border-top:none;border-left:none;color:windowtext;text-align:center;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(252,213,180);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + salaryVO.성명 + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.기본급) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.성과급) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.인센티브) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.식대보조) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(253,233,217);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.지급액계) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.국민연금) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.건강보험) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.고용보험) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.장기요양보험) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.건강보험정산) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.요양보험정산) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.소득세) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.소득세정산) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.지방소득세) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.지방세정산) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(253,233,217);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.공제합계) + "</font></td>\n" +
                "  <td align=\"right\" style=\"border-top:none;border-left:none;color:windowtext;border-right:0.5pt solid windowtext;border-bottom:0.5pt solid windowtext;background:rgb(253,233,217);padding-top:1px;padding-right:1px;padding-left:1px;vertical-align:middle\"><font face=\"arial, sans-serif\">" + mailService.formatNumberWithCommas(salaryVO.차인지급액) + "</font></td>\n" +
                " </tr>\n" +
                "</tbody></table></div>");

        // 비고(인센티브내역, 추가전달 사항)
        //    <pre> 태그를 이용하여 엑셀 셀 에 있는 내용을 출력
        if(!salaryVO.인센티브내역.equals("")) {
            sbBody.append("<br>");
            sbBody.append("<div class=\"gmail_default\" style=\"color:rgb(0,0,0)\"><font face=\"arial, sans-serif\">※ 비고</font></div>");
            sbBody.append("<pre>");
            sbBody.append(salaryVO.인센티브내역);
            sbBody.append("</pre>");
        }

        // 격려 문구
        sbBody.append("<br>");
        sbBody.append("<div class=\"gmail_default\" style=\"color:rgb(0,0,0)\"><font face=\"arial, sans-serif\">앞으로도 부가가치 높은 서비스와 제품을 개발하고, 기존 고객이 우리 제품과 서비스들을 더 많이 사용할 수 있도록 힘써 주시기를 부탁 드립니다.</font></div>");

        // signature
        sbBody.append("<br>");
        sbBody.append("<div dir=\"ltr\" class=\"gmail_signature\"><div dir=\"ltr\"><font color=\"#666666\" face=\"trebuchet ms, sans-serif\"><b><span lang=\"EN-US\">Ae-Kyung Kwon</span></b><br></font><div><p class=\"MsoNormal\"><font color=\"#666666\" face=\"trebuchet ms, sans-serif\"><span lang=\"EN-US\">MASTER (Part Leader) |&nbsp;</span><b><span lang=\"EN-US\">JADECROSS</span></b><span lang=\"EN-US\">&nbsp;-&nbsp;<i>IT Medical Center</i></span><span lang=\"EN-US\">&nbsp;|&nbsp;</span><span lang=\"EN-US\"><a href=\"http://www.jadecross.com/\" target=\"_blank\" data-saferedirecturl=\"https://www.google.com/url?q=http://www.jadecross.com/&amp;source=gmail&amp;ust=1755878094286000&amp;usg=AOvVaw2SVIyHAkqeBUr6Ydvf0aO9\">www.jadecross.com</a></span></font></p><p class=\"MsoNormal\"><font color=\"#666666\" face=\"trebuchet ms, sans-serif\"><b><span lang=\"EN-US\">T</span></b><span lang=\"EN-US\">&nbsp;02.<span><span>5</span></span><span><span>5</span></span>2.7773 |&nbsp;<b>M</b>&nbsp;010.4664.0231 |&nbsp;<b>F</b>&nbsp;02.<span><span>5</span></span><span><span>5</span></span>2.6988</span></font></p><p class=\"MsoNormal\"><span lang=\"EN-US\"><font color=\"#666666\" face=\"trebuchet ms, sans-serif\">#619, 309, Gangnam-daero, Seocho-gu, Seoul, 06628, Korea</font></span></p><p class=\"MsoNormal\"><span lang=\"EN-US\"><font color=\"#666666\" face=\"trebuchet ms, sans-serif\"><a href=\"mailto:akkwon@jadecross.com\" target=\"_blank\">akkwon@jadecross.com</a>&nbsp;<b>|</b></font></span></p></div></div></div>");

        try {
            mailService.sendHtmlEmail(salaryVO.이메일, sbTitle.toString(), sbBody.toString());
        } catch (MessagingException e) {
            retValue = e.getMessage();
//            throw new RuntimeException(e);
        }

        return retValue;
    }
}
