package ru.vasko1300.CoreModules;

interface NumberGenerator<T extends Number> {
    boolean cond(T arg);
}

public class K6_1_9_NumberGenerator {
    public static NumberGenerator<? super Number> getGenerator() {
        return n -> n.intValue() > 0 ? true : false;
    }
    static void main(String[] args) {
        System.out.println(getGenerator().cond(1.0));
    }
}
