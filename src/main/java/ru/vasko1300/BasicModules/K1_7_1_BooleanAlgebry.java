package ru.vasko1300.BasicModules;

public class K1_7_1_BooleanAlgebry {
    public static void main(String [] args){
        boolean a = (7+8)*5 > 7+8*5; //75>47 true
        boolean b = (7+8)*4 != 7+4*5; //60 !=27 true
        boolean c = 3+4 > 9+1 & 16-5 > 3*4; //7>10 & 11>12 (false & false) false
        boolean d = 16/2 < 6+2 | 4+5 <= 4*5; //8<8 | 9<=20 (false | true) true
        boolean e = !(3*4 < 7+8); // !(12<15) false
        System.out.println(a + "\n" + b + "\n" + c + "\n" + d + "\n" + e);
    }
}
