package ru.vasko1300.CoreModules;

public class K1_6_6_parseAndPrintNumber {
    public static void main(String[] args) {
        K1_6_6_parseAndPrintNumber parsObj = new K1_6_6_parseAndPrintNumber();
        String string = "1234567";
        parsObj.parseAndPrintNumber(string);
    }

    public void parseAndPrintNumber(String str) {
        int number = Integer.valueOf(str);
        System.out.println(number / 2);
    }
}
