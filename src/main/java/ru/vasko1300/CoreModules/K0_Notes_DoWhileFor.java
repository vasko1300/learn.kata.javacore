package ru.vasko1300.CoreModules;

public class K0_Notes_DoWhileFor {
    public static void main(String[] args) {
        int i = 0;

        while (i < 5) {             // Цикл с предусловием
            System.out.println(i);
            i++;
        }

        do {// Гарантирует хотя бы раз выполнить инструкции, даже если условие while изначально false
            System.out.println(i);
            i--;
        }
        while (i > 0);

        for (int x = 0; x < 10; x++) {
            if (x == 5) {
                break;  // Позволяет независимо от истинности условия for прервать цикл. Например,
                // нам нужно отловить исключительный случай
            }
            if (x == 3) {
                System.out.println("Для 3х стандартный вывод не делаем и переходим сразу к следующему циклу (4)");
                continue; // прекращаем выполнять инструкции в этом цикле и переходим к следующему
            }
            System.out.println(x);
        }
    }
}
