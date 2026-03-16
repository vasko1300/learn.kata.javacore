package ru.vasko1300.CoreModules;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class K1_6_8_isGmailOrOutlook {
    public static void main(String[] args) {
        String emailA = "vk13@gmail.com";
        String emailB = "@gmail.com";
        System.out.println(isGmailOrOutlook(emailA));
        System.out.println(isGmailOrOutlook(emailB));
    }

    public static boolean isGmailOrOutlook(String email) {
        Pattern p = Pattern.compile("[a-zA-Z0-9]+@(gmail.com|outlook.com)");
        Matcher m = p.matcher(email);
        return m.matches();
    }
}
