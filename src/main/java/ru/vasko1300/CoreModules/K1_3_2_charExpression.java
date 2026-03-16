package ru.vasko1300.CoreModules;

public class K1_3_2_charExpression {
    public static void main(String[] args) {
        int a = -1;
        charExpression(a);
    }
    public static char charExpression(int a) {
        char backslash = '\\'; // Экранируем обратный слэш, чтобы Java интерпретировала его буквально
        char newChar = (char) (backslash + a);
        return newChar;
    }
}
