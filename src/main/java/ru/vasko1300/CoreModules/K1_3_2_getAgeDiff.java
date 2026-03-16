package ru.vasko1300.CoreModules;

public class K1_3_2_getAgeDiff {
    public static void main(String[] args) {
        byte age1 = 3;
        byte age2 = 2;
        getAgeDiff(age1, age2);
    }
    public static byte getAgeDiff(byte age1, byte age2) {
        byte ageDifference = (byte) Math.abs(age1 - age2);
        return ageDifference;
    }
}
