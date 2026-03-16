package ru.vasko1300.CoreModules;

import java.util.function.ObjDoubleConsumer;
import java.util.function.UnaryOperator;

public class K6_1_8_sqrt {
    static void main(String[] args) {
        System.out.println(new K6_1_8_sqrt().sqrt().apply(7));
    }
    public UnaryOperator<Integer> sqrt() {
        return i -> i * i;
    }
}
