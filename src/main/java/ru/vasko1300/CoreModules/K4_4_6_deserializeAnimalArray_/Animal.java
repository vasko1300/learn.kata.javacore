package ru.vasko1300.CoreModules.K4_4_6_deserializeAnimalArray_;

import java.io.Serializable;
import java.util.Objects;


class Animal implements Serializable {
    private final String name;

    public Animal(String name) {
        this.name = name;
    }
    // Геттер добавлен исключительно для проверки результата работы метода. На сам метод он не влияет
    String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Animal) {
            return Objects.equals(name, ((Animal) obj).name);
        }
        return false;
    }
}