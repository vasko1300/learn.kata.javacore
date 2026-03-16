package ru.vasko1300.CoreModules;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

public class K5_2_14_getSalesMap {
    static void main() {
        String salesData =
                "Алексей 3000\n" +
                "Дмитрий 9000\n" +
                "Антон 3000\n" +
                "Алексей 7000\n" +
                "Антон 8000";
        Reader reader = new StringReader(salesData);
        System.out.println(getSalesMap(reader));;
    }
    public static Map getSalesMap(Reader reader) {
        Map<String, Long> salesMap = new HashMap<>();
        try (BufferedReader bf = new BufferedReader(reader)) {
            String line;
            while ((line = bf.readLine()) != null) {
                String[] entry = line.split(" ");
                if (!salesMap.containsKey(entry[0])) {
                    salesMap.put(entry[0], Long.parseLong(entry[1]));
                } else {
                    salesMap.put(entry[0], salesMap.get(entry[0]) + Integer.parseInt(entry[1]));
                }
            }
            bf.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return salesMap;
    }
}
