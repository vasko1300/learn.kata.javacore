package ru.vasko1300.BasicModules;

public class K1_4_4_Integer {
    public static void main(String[] args){
        String a = "1100001001";
        String b = "33332";
        calc (a, b);
        numerologists();
    }
    public static void calc (String x, String y){
        int a1 = Integer.parseInt(x, 2);
        int b1 = Integer.getInteger(y, 5);
        System.out.println(a1 + " and " + b1);
        if (a1 >= b1){
            int c = a1 - b1;
            System.out.println(Integer.toString(c, 3));
        }
        else {
            int c = b1 - a1;
            System.out.println(Integer.toString(c, 3));
        }
    }
    public static void numerologists(){
        String largestInt = Integer.toString(Integer.MAX_VALUE, 8);
        int count = largestInt.length();
        System.out.println(largestInt);
        System.out.println(count);
    }
}
