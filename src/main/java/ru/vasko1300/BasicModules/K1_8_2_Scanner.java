package ru.vasko1300.BasicModules;

import java.util.Scanner;

public class K1_8_2_Scanner {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Как вас зовут?");
        String name = in.nextLine();
        System.out.printf("Здравствуйте, %s!", name);
        in.close();
    }
}
