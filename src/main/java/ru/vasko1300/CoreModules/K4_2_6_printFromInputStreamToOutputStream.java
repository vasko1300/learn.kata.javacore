package ru.vasko1300.CoreModules;

import java.io.*;
import java.util.Arrays;

public class K4_2_6_printFromInputStreamToOutputStream {
    public static void main(String[] args) {
        byte[] buffer = new byte[]{3, 10, 4, 5, 7};
        try (ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            print(bais, baos);
        } catch (IOException e) {
            e.getMessage();
        }
    }
    public static void print(InputStream inputStream, OutputStream outputStream) throws IOException {
        int number;
        while ((number = inputStream.read()) != -1) {
            if (number % 2 == 0) {
                outputStream.write(number);
                System.out.println(number);
            }
        }
        outputStream.flush();
    }
}
