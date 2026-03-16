package ru.vasko1300.CoreModules.K4_4_6_deserializeAnimalArray_;

import java.io.*;
import java.util.Arrays;

public class Program {
    public static void main(String[] args) {
        String[] names = {"Alex", "Bobby", "John", "Carl"};
        Animal[] animals = new Animal[names.length];
        for (int i = 0; i < animals.length; i++) {
            animals[i] = new Animal(names[i]);
        }
        byte[] data = serializeAnimal(animals);

        Animal[] animalRecovered = deserializeAnimalArray(data);
//        byte[] incorrectData = null;
//        Animal[] animalsException = deserializeAnimalArray(incorrectData);
    }

    public static byte[] serializeAnimal(Animal[] animals) {
        byte[] data = null;
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeInt(animals.length);
            for (int i = 0; i < animals.length; i++) {
                oos.writeObject(animals[i]);
            }
            oos.flush();
            data = baos.toByteArray();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return data;
    }

    public static Animal[] deserializeAnimalArray(byte[] data) {
        Animal[] animals = null;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            animals = new Animal[ois.readInt()];
            for (int i = 0; i < animals.length; i++) {
                animals[i] = (Animal) ois.readObject();
            }
        } catch (IOException | ClassNotFoundException | ClassCastException | NegativeArraySizeException  e) {
            throw new IllegalArgumentException(e.getMessage());
        }
        return animals;
    }
}