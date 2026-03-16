package ru.vasko1300.CoreModules;

public class K2_1_5_catchCat {
    public static void main(String[] args) {
        Cat myCat = new Cat();
        Dog myDog = new Dog();
        myDog.catchCat(myCat);
    }

    public static class Cat {
        public void sayHello() {
            System.out.println("Мяу!");
        }
    }

    public static class Dog {
        public void sayHello() {
            System.out.println("Гав!");
        }

        public void catchCat(Cat cat) {
            System.out.println("Кошка поймана");
            this.sayHello();
            cat.sayHello();
        }
    }
}
