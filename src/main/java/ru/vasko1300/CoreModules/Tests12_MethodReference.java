package ru.vasko1300.CoreModules;

import java.util.Arrays;
import java.util.stream.Stream;

interface Calculator {
    int execute(int a, int b, int op);
}
interface NotebookBuilder {
    Tests12_MethodReference.Notebook createNotebook(String theme);
}
interface NotebookArrayBuilder {
    Tests12_MethodReference.Notebook[] createNotebookArray(int size);
}
public class Tests12_MethodReference {
    public static void main(String[] args) {
        int a = 7;
        int b = 11;
        int n = 3;
        Calculator computer = Tests12_MethodReference::calc;
        System.out.println(computer.execute(a, b, n));
        System.out.println(((Calculator) Tests12_MethodReference::calc).execute(a, b, n));

        NotebookBuilder nbCreator = Notebook::new;
        Notebook nb = nbCreator.createNotebook("Mathematics");
        System.out.println(nb.getTheme());

        NotebookArrayBuilder nbArrayCreator = Notebook[]::new;
        Notebook[] notebooks = nbArrayCreator.createNotebookArray(3);
        String[] themes = {"Mathematics", "Physics", "History"};
        for (int i = 0; i < notebooks.length; i++) {
            notebooks[i] = nbCreator.createNotebook(themes[i]);
        }
        System.out.println(notebooks.length);
        for (Notebook notebook : notebooks) {
            System.out.println(notebook.getTheme());
        }

        Notebook[] notebooks1 = Stream.of(themes)
                .map(Notebook::new)
                .toArray(Notebook[]::new);
        System.out.println(notebooks1.length);
        Arrays.stream(notebooks1).map(Notebook::getTheme).forEach(System.out::println);
    }

    private static int calc(int a, int b, int operation) {
        switch (operation) {
            case 1: return a + b;
            case 2: return a - b;
            case 3: return a * b;
            case 4: return a / b;
            default: return 0;
        }
    }
    public static class Notebook {
        private String theme;
        Notebook(String theme) {
            this.theme = theme;
        }
        String getTheme() {
            return theme;
        }
    }
}
