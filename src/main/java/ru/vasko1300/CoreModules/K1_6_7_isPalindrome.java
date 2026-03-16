package ru.vasko1300.CoreModules;

public class K1_6_7_isPalindrome {
    public static void main(String[] args) {
        String string = "Was it a cat I saw?";
        System.out.println(isPalindrome(string));
    }
    public static boolean isPalindrome(String text) {
        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "");
        String reversed = new StringBuilder(cleaned).reverse().toString();
        boolean isEqual = cleaned.equalsIgnoreCase(reversed);
        return isEqual;
    }
}
