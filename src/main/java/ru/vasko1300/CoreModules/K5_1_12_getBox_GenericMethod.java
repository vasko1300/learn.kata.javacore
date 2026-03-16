package ru.vasko1300.CoreModules;

public class K5_1_12_getBox_GenericMethod {
    public static void main(String[] args) {

    }
    public static class Box<T> {
        private T object;
        public static <U> Box<U> getBox() {
            return new Box<>();
        }
    }
}