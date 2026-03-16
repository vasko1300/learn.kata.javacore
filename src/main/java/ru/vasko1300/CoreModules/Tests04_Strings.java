package ru.vasko1300.CoreModules;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Tests04_Strings {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("(\\d+)");
        Matcher m = p.matcher("Цена: 120, скидка: 20");

        while (m.find()) {
            System.out.println("Найдено: " + m.group() + " от " + m.start() + " до " + m.end());
        }

        String s1 = "Hello World";
        Pattern p1 = Pattern.compile("Hello");
        Matcher m1 = p1.matcher(s1);
        m1.replaceAll("Bro");
        System.out.println(m1);
    }
}
