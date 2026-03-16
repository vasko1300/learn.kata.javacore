package ru.vasko1300.CoreModules;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static java.util.Arrays.sort;

public class K4_3_6_readAsString {
    public static void main(String[] args) throws IOException {
        String text = new String(new char[] {48, 49, 50, 51});

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (Writer writer = new OutputStreamWriter(baos, StandardCharsets.US_ASCII)) {
            writer.write(text);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        System.out.println("Result: " + readAsString(bais, StandardCharsets.US_ASCII));
    }
    public static String readAsString(InputStream inputStream, Charset charset) throws IOException {
        int c;
        StringBuilder sb = new StringBuilder();

        try (Reader reader = new InputStreamReader(inputStream, charset)) {
            while ((c = reader.read()) != -1) {
                sb.append((char) c);
            }
        }
        return sb.toString();
    }
}
