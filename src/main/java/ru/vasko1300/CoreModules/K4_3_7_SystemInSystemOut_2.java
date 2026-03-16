package ru.vasko1300.CoreModules;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class K4_3_7_SystemInSystemOut_2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String line;
            while ((line = br.readLine()) != null && !line.equals("exit")) {
                Arrays.stream(line.split(" ")).forEach(s -> list.add(s));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }
        double result = list.stream()
                .map(s -> {
                    try {
                        return Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        return 0.0;
                    }
                })
                .mapToDouble(Double::doubleValue)
                .sum();
        System.out.printf("%6f", result);
    }
}
