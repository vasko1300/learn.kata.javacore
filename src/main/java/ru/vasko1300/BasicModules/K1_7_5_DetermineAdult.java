package ru.vasko1300.BasicModules;

public class K1_7_5_DetermineAdult {
    public static void main(String[] args){
        int myAge1 = 42;
        int myAge2 = 17;
        int myAge3 = -1;
        System.out.println(determineAdult(myAge1));;
        System.out.println(determineAdult(myAge2));
        System.out.println(determineAdult(myAge3));
    }
    public static boolean determineAdult(int age){
        if (age <0){
            System.out.println("Ошибка! Введите правильный возраст.");
            return false;
        } else if (age <18) return false;
        else return true;
    }
}
