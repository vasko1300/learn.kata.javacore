package ru.vasko1300.CoreModules;

import java.io.*;

public class K4_2_5_sumOfStream {
    public static void main(String[] args) {
        byte[] byteBuffer = new byte[]{1, 2, 4, 10};
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("c://java/data02.bin"))) {
            for (int i = 0; i < byteBuffer.length; i++) {
                dos.writeByte(byteBuffer[i]);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try (FileInputStream fis = new FileInputStream("c://java//data02.bin")){
            System.out.println(sumOfStream(fis));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    public static int sumOfStream(InputStream inputStream) throws IOException {
        DataInputStream dis = new DataInputStream(inputStream);
        int available = dis.available();
        int sum = 0;
        for (int i = 0; i < available; i++) {
            sum += (int) dis.readByte();
        }
        return sum;
    }
}
