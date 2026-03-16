package ru.vasko1300.BasicModules;

import java.util.Scanner;

public class K1_8_1_Scanner {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Введи число: ");
        int num = in.nextInt();
        System.out.printf("Введенное число %d \n", num);
        in.close();
    }
}
