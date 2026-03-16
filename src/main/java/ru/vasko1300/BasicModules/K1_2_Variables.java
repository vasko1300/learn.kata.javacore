package ru.vasko1300.BasicModules;

public class K1_2_Variables {
    public static void main(String[] args) {
        byte varbyte = 120;
        short varshort = 30000;
        int varint = 2_000_000_000;
        long varlong = 9_000_000_000_000_000_000L;
        boolean varboolean = true;
        char varchar = 't';
        double vardouble = 5.5;
        float varfloat = 7.3f;

        varbyte = 121;
        varshort = 30001;
        varint = 2_000_000_001;
        varlong = 9_000_000_000_000_000_100L;
        varboolean = false;
        varchar = 105;
        vardouble = 505.107;
        varfloat = 1743.275f;

        System.out.println(varbyte);
        System.out.println(varshort);
        System.out.println(varint);
        System.out.println(varlong);
        System.out.println(varboolean);
        System.out.println(varchar);
        System.out.println(vardouble);
        System.out.println(varfloat);
    }
}
