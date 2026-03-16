package ru.vasko1300.BasicModules;

class MyClass {
    int value;

    MyClass setValue(int value) {
        this.value = value;
        return this;
    }
    public static void main(String[] args){
        MyClass obj = new MyClass();
        obj.setValue(10);
        System.out.println(obj);
    }
}