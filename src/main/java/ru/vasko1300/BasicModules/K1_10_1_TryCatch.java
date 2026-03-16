package ru.vasko1300.BasicModules;

public class K1_10_1_TryCatch {
    public static void main(String[] args){
        try {
            int[] myArray = new int[5];
            myArray[5] = 45;
            System.out.println(myArray[5]);
        }
        catch (Exception ex){
            System.out.println("adsf");;
        }
    }
}
