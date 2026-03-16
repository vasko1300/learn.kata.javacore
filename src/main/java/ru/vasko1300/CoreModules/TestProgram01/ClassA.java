package ru.vasko1300.CoreModules.TestProgram01;

public class ClassA {
    private int number = 0;
    static int instanceQty = 0;

    ClassA(int number) {
        this.number = number;
        instanceQty += 1;
        System.out.println("New ClassA instance. Total qty of ClassA instances is: " + instanceQty);
    }
    int getNumber() {
        System.out.println("Instance number is " + number);
        return number;
    }
    static void showInstantceQty() {
        System.out.println(instanceQty);
    }
}
