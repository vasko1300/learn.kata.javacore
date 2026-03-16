package ru.vasko1300.CoreModules;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

interface Action {
    int apply(int a, int b);
}
interface Operation {
    boolean apply(int a);
}
interface Function1 {
    String execute(int a, int b);
}

public class Tests11_FunctionalInterfacesAndLyambda {
    static int a = 7, b = 3;
    static int myMethod(int a, int b, Action action) {
        return action.apply(a, b);
    }

    static void main(String[] args) {
        Action act = new Action() {
            @Override
            public int apply(int a, int b) {
                return a * b;
            }
        }; // Создаем объект, объявляя его поведение (умножение)
        Action act2;
        try {
            act2 = act.getClass().newInstance(); // Создаем объект того же класса/поведения
            System.out.println(act.getClass());
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        System.out.println(act.apply(a, b) + " - act.apply"); // Запуск метода. Поведение умножения
        System.out.println(act2.apply(a, b) + " - act2.apply"); // Запуск метода. Поведение аналогичное поведению у act

        System.out.println(
                myMethod(a, b, new Action() { // Создаем объект при вызове метода, одновременно объявляем поведение (сложение)
                    @Override
                    public int apply(int a, int b) {
                        return a + b;
                    }
                }) + " - myMethod(a, b, anonimousActionObject > apply)"
        );
        new Tests11_FunctionalInterfacesAndLyambda().instanceMethod();

        Action act3 = (a, b) -> a ^ b;
        System.out.println(act3.apply(a, b) + " - act3.apply (остаток) через лямбду");
        System.out.println(((Action) ((a, b) -> a ^ b)).apply(a, b) + " - тут даже переменную Action не создавали сразу кастировали лямбду и применили apply");

        Operation op = n -> n%2 == 0;
        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(sum(numbers, op) + " - Сумма четных в массиве через лямбду");
        System.out.println(sum(numbers, n -> n % 3 == 0) + " - Сумма делимых на 3 в массиве, лямбда без отдельного объявления");

        for (int i = 0; i <= 4; i++) {
            System.out.println(action(i).execute(a, b));
        }
    }
    private static Function1 action(int n) {
        switch (n) {
            case 0: return (a, b) -> (a + b) + " - сложение через калькулятор";
            case 1: return (a, b) -> a - b + " - вычитание через калькулятор";
            case 2: return (a, b) -> a * b + " - умножение через калькулятор";
            case 3: return (a, b) -> a / b + " - деление через калькулятор";
            case 4: return (a, b) -> a % b + " - остаток деления через калькулятор";
            default: return (a, b) -> 0 + " - нештатная ситуация";
        }
    }
    void instanceMethod() {
        Action act = new Action() {
            @Override
            public int apply(int a, int b) {
                return a / b;
            }
        };
        Constructor[] constructors = act.getClass().getDeclaredConstructors(); // Достаем конструкторы (у анонимного класса он один, но метод возвращает массив конструкторов)
        Object[] params = new Object[1]; // Записываем ссылку на текущий объект в массив параметров (будем применять в конструкторе при создании нового объекта)
        params[0] = this;
        Action act2 = null; // Создаем переменную нового объекта
        try {
            // Constructors[0] возвращает конструктор act. От него вызываем новый инстанс и передаем параметры в конструктор.
            act2 = (Action) constructors[0].newInstance(params);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }

        System.out.println(act.apply(a, b) + " - instanceMethod > act.apply(/)");
        System.out.println(act2.apply(a, b) + " - instanceMethod > act2.apply(/)");
    }
    static int sum(int[] numbers, Operation op) {
        int sum = 0;
        for (int i : numbers) {
            if (op.apply(i)) sum += i;
        }
        return sum;
    }
}