package ru.vasko1300.BasicModules;

public class K1_3_4_isPalindrome {
    public static void main(String[] args) {
        String original = "Eva, Can I Stab Bats In A Cave?";
        System.out.println(isPalindrome(original));
    }
    public static boolean isPalindrome (String text){
        String cleaned = text.replaceAll("[^a-zA-Z0-9]", "");
        String reversed = new StringBuilder(cleaned).reverse().toString();

        System.out.println(cleaned);
        System.out.println(reversed);
        boolean isEqual = (reversed.equalsIgnoreCase(cleaned));
        System.out.println(isEqual);
        return isEqual;
    }
}
