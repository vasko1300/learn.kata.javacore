package ru.vasko1300.CoreModules;

public class K0_Notes_StackTrace {
    public static void main(String[] args) {
        methodA();
    }

    public static void methodA() {
        methodB();
    }

    public static void methodB() {
        printStack();
    }

    public static void printStack() {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();

        System.out.println("📚 Stack trace:");
        for (int i = 0; i < stack.length; i++) {
            System.out.println("  at " + stack[i]);
        }
    }
}
