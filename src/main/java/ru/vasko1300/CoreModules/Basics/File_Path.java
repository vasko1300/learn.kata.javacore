package ru.vasko1300.CoreModules.Basics;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class File_Path {
    public static void main(String[] args) throws IOException {
        File dir1 = new File("src//KataJavaCore//Basics//dir1"); // Не создает директорию автоматически
//        dir1.mkdir(); // Ничего не делает, если директория уже есть. Если ее нет, то создает ее
        System.out.println(dir1.mkdir()); // Возвращает true, если команда создала директорию, и false, если нет
        System.out.println(dir1.exists()); // Проверяет существование директории

        File dir2 = new File("src//KataJavaCore//Basics//dir1//0//2//0");
        System.out.println(dir2.mkdirs()); // Создает всю цепочку отсутствующих директорий вплоть до конечной указанной
        System.out.println("Absolute Path: " + dir2.getAbsolutePath());
        System.out.println("Path: " + dir2.getPath());
        System.out.println("Canonical Path: " + dir2.getCanonicalPath());
        System.out.println("Short name: " + dir2.getName());
        System.out.println("Parent name: " + dir2.getParent());

        File tempDir = new File("src//KataJavaCore//Basics//temp_" + System.currentTimeMillis());
        File tempFile = new File(tempDir, System.currentTimeMillis() + ".txt");
        tempDir.mkdir();
        tempFile.createNewFile();

        File fileToCheckSize = new File(dir1, "file.txt");
        fileToCheckSize.createNewFile();
        System.out.println(fileToCheckSize.length());

        long modifiedUnix = fileToCheckSize.lastModified();
        LocalDateTime modifiedNormal = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(modifiedUnix), // ofEpochMilli для времени с миллисекундами, ofEpochSecond для секунд
                ZoneId.systemDefault()
        );
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        String modifiedFormatted = modifiedNormal.format(formatter);
        System.out.println(modifiedFormatted);

        for (String file : dir1.list()) {
            System.out.println(file);
        }

        // CHANNELS, PATH
        Path path = Paths.get(dir1.getAbsolutePath() + "//fileByPathAndFiles.txt");
        Files.createFile(path);
    }
}
