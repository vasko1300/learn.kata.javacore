package ru.vasko1300.CoreModules;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Tests09_StreamsAndReaderBasics {
    public static void main(String[] args) {
        bufferVersusSystem();
//        nonAsciiToAscii();
//        charToInt();
//        bufferedWriterBasics();
//        writerAndReaderBasics();
//        binOrNotBin();
//        ioStreamReaderAndFileEncoding();
//        dosAndDis();
//        bosToFos();
//        baisToBis();
//        baosToFos();
//        byteArrayOutputStream();
    }
    static void bufferVersusSystem() {
        long start1 = System.nanoTime();
        for (int i = 0; i < 10000; i++) {
            System.out.print("test");
        }
        long time1 = System.nanoTime() - start1;

        long start2 = System.nanoTime();
        try {
            BufferedWriter br = new BufferedWriter(new OutputStreamWriter(System.out));
            for (int i = 0; i < 10000; i++) {
                br.write("test");
            }
//            br.flush();
        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }
        long time2 = System.nanoTime() - start2;
        System.out.println("\n" + time1/1_000_000 + "\n" + time2/1_000_000);
    }
    static void nonAsciiToAscii() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Writer writer = new OutputStreamWriter(baos, StandardCharsets.US_ASCII);
        try {
            writer.write("ы");
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        byte[] baosArray = baos.toByteArray();
        for (int i = 0; i < baosArray.length; i++) {
            System.out.print((char) baosArray[i]);
        }
        System.out.println(Arrays.toString(baosArray));
    }
    static void charToInt() {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream dos = new DataOutputStream(baos)) {
            dos.writeUTF("Ы");
            System.out.println(Arrays.toString(baos.toByteArray()));
            System.out.println(Arrays.toString("Ы".getBytes()));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void bufferedWriterBasics() {
        String text = "Выполняется запись в файл через буфер!\nЭто вторая строка текста";
        try (BufferedWriter bufWriter = new BufferedWriter(new FileWriter("c://java//bufWriter.txt"))) {
            bufWriter.write(text);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try (BufferedReader bufReader = new BufferedReader(new FileReader("c://java//bufWriter.txt"));
             BufferedReader br = new BufferedReader(new FileReader("c://java//bufWriter.txt"))) {

            System.out.println("Читаем посимвольно:");
            int c;
            while ((c = bufReader.read()) != -1) {
                System.out.print((char) c);
            }

            System.out.println("\nЧитаем построчно:");
            String s;
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter bw = new BufferedWriter(new FileWriter("c://java//consoleToFile.txt"))) {
            String textFromConsole;
            while (!(textFromConsole = br.readLine()).equals("ESC")) {
                bw.write(textFromConsole + "\n");
                bw.flush();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void writerAndReaderBasics() {
        try (FileWriter writer = new FileWriter("c://java//writer.txt", false);
             FileReader reader = new FileReader("c://java//writer.txt")) {
            String text = "Hello Gold!";
            writer.write(text);
            writer.append('\n');
            writer.append('E');
            writer.flush();

            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try (FileReader reader = new FileReader("c://java//writer.txt")) {
            char[] buf = new char[256];
            int c;
            System.out.println("\nTry to read through buffer:");
            while ((c = reader.read(buf)) > 0) {
                if (c < 256) {
                    buf = Arrays.copyOf(buf, c);
                }
                System.out.print(buf);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void binOrNotBin() {
        try (FileOutputStream fos1 = new FileOutputStream("c://java//binOrNotBin(dosToFos).txt");
             FileOutputStream fos2 = new FileOutputStream("c://java//binOrNotBin(bosToFos).txt");
             DataOutputStream dos = new DataOutputStream(fos1);
             BufferedOutputStream bos = new BufferedOutputStream(fos2)) {
            byte[] byteBuffer = new byte[]{65, 66, 97, 49};
            int[] intBuffer = new int[]{65, 66, 97, 49};
//            char[] charBuffer = new char[] {'A', 'B', 'C', 'a', '1'};
//            byte[] byteBuffer2 = new byte[5];
//            for (int i = 0; i < charBuffer.length; i++) {
//                byteBuffer2[i] = (byte) charBuffer[i];
//                System.out.println(byteBuffer2[i]);
//            }
//            for (int i = 0; i < charBuffer.length; i++) {
//                dos.writeByte(charBuffer[i]);
//            }
            for (int i = 0; i < byteBuffer.length; i++) {
                dos.writeInt(byteBuffer[i]);
            }

            bos.write(byteBuffer);
//            for (int i = 0; i < intBuffer.length; i++) {
//                bos.write(intBuffer[i]);
//            }
        } catch (IOException e) {
            e.getMessage();
        }
    }
    static void ioStreamReaderAndFileEncoding() {
        InputStreamReader reader = new InputStreamReader(System.in);
        OutputStreamWriter writer = new OutputStreamWriter(System.out);
        System.out.println(System.getProperty("file.encoding"));
        System.out.println(reader.getEncoding());
        System.out.println(writer.getEncoding());
        System.out.println(java.util.Locale.getDefault());
    }
    static void dosAndDis() {
        Person tom = new Person("Tom", 34, 180.5, false);
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("c://java//data01.bin"))) {
            dos.writeUTF(tom.name);
            dos.writeInt(tom.age);
            dos.writeDouble(tom.height);
            dos.writeBoolean(tom.married);
            System.out.println("File has been written");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try (DataInputStream dis = new DataInputStream(new FileInputStream("c://java//data01.bin"))) {
            String name = dis.readUTF();
            int age = dis.readInt();
            double height = dis.readDouble();
            boolean married = dis.readBoolean();
            System.out.printf("Name: %s. Age: %d. Height: %.1f. Married: %b", name, age, height, married);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void bosToFos() {
        String text = "Joking";
        byte[] buffer = text.getBytes();
        try (FileOutputStream fos = new FileOutputStream("c://java//fos105_1.txt");
             BufferedOutputStream bos = new BufferedOutputStream(fos)) {
            bos.write(buffer, 0, buffer.length);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void baisToBis() {
        String text = "My new career";
        byte[] buffer = text.getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
        try (BufferedInputStream bis = new BufferedInputStream(bais)) {
            int c;
            while ((c = bis.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    static void baosToFos() {
        String text = "Pinterest";
        byte[] buffer = text.getBytes();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            baos.write(buffer);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        try (FileOutputStream fos = new FileOutputStream("c://java//hello.txt")) {
            fos.write(baos.toByteArray());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void byteArrayOutputStream() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        String text = "HelloWorld!";
        byte[] buffer = text.getBytes();
        try {
            baos.write(buffer);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println(baos.toString());
    }
    static void byteArrayInputStream() {
        String text = "HelloWorld!";
        byte[] array = text.getBytes();
        ByteArrayInputStream byteStream = new ByteArrayInputStream(array);
        int count;
        while ((count = byteStream.read()) != -1) {
            System.out.print((char) count);
        }
    }
    static void fileInputOutputStream() {
        try (FileOutputStream fos = new FileOutputStream("C://Java//321.txt");
             FileInputStream fin = new FileInputStream("C://Java//123.txt")) {

            byte[] buffer = new byte[3];
            while (fin.read(buffer) != -1) {
                fos.write(buffer);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
class Person {
    String name;
    int age;
    double height;
    boolean married;

    Person(String n, int a, double h, boolean m) {
        name = n;
        age = a;
        height = h;
        married = m;
    }
}