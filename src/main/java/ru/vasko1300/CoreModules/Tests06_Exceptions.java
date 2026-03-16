package ru.vasko1300.CoreModules;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Tests06_Exceptions {
    public static void main(String[] args) {
        try {
            throw new MyException1("MyException1 from main manually thrown");
        } catch (MyException1 e) {
            System.out.println(e.getMessage());
        }

        try {
            someMethod();
        } catch (MyException1 e) {
            e.getClass();
        }
    }

    static void someMethod() throws MyException1{
        try {
            throw new MyException1(404);
        } catch (MyException1 e) {
            System.out.println("Exception ID from someMethod is: " + e.exceptionID);
            System.out.println(e.toString());
        }
        try {
            throw new MyException2();
        } catch (MyException2 e) {
            throw new MyException1(e);
        }
    }

}
class MyException1 extends Exception {
    MyException1() {
        super();
    }

    MyException1(String message) {
        super(message);
    }

    MyException1(Throwable cause) {
        super(cause);
    }

    MyException1(String message, Throwable cause) {
        super(message, cause);
    }
    int exceptionID = 0;
    MyException1(int exceptionID) {
        this.exceptionID = exceptionID;
    }
}
class MyException2 extends Exception {
    MyException2() {
        super();
    }

    MyException2(String message) {
        super(message);
    }

    MyException2(Throwable cause) {
        super(cause);
    }

    MyException2(String message, Throwable cause) {
        super(message, cause);
    }
    int exceptionID = 0;
    MyException2(int exceptionID) {
        this.exceptionID = exceptionID;
    }
}
