package ru.vasko1300.CoreModules;

import java.util.Arrays;

public class K5_1_14_DynamicArray {
    public static void main(String[] args) {
        DynamicArray<Integer> integers = new DynamicArray<>();
        DynamicArray<String> strings = new DynamicArray<>();
        integers.add(1);
        System.out.println(integers.get(0));
        integers.add(2);
        System.out.println(integers.get(1));
        integers.add(3);
        System.out.println(integers.get(2));
        integers.add(4);
        System.out.println(integers.get(3));
//        System.out.println(strings.get(0));
    }
    public static class DynamicArray<T> {
        public Object[] array = new Object[3];
        public int size = 0;
        public void add(T el) {
            if (array.length == size) {
                array = Arrays.copyOf(array, size + 3);
                System.out.println("pip");
            }
            array[size] = el;
            size += 1;
        }
        public void remove(int index) {
            size -= 1;
            System.arraycopy(array, index + 1, array, index, size - index);
        }
        public T get(int index) {
            return (T) array[index];
        }
    }
}
