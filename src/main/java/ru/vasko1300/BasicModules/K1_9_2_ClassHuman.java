package ru.vasko1300.BasicModules;

public class K1_9_2_ClassHuman {
    public static void main(String[] args){
        Human obj = new Human("Tom", 18);
        obj.sayHello();
    }
    public static class Human{
        String name;
        int age;

        public Human(String name, int age){
            this.name = name;
            this.age = age;
        }
        public void sayHello(){
            System.out.printf("Привет, меня зовут %s, мне %d лет.", name, age);
        }
    }
}