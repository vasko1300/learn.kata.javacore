package ru.vasko1300.CoreModules.TestProgram01;

import java.io.IOException;

public class ProgramWithSeveralClasses {
    public static void main(String[] args) {
//        try {
//            exceptionTest();
//        } catch (RuntimeException e) {
//            System.out.println("Main: Получена ошибка: " + e.getMessage());
//            System.out.println("Main: Кол-во подавленных исключений: " + e.getSuppressed().length);
//            for (Throwable suppressed : e.getSuppressed()) {
//                System.out.println("- " + suppressed.getMessage());
//            }
//        }
//        try {
//            exceptionTest2();
//        } catch (Exception e) {
//            System.out.println("Main: Получена ошибка: " + e.getMessage());
//            System.out.println("Main: Кол-во подавленных исключений: " + e.getSuppressed().length);
//            for (Throwable suppressed : e.getSuppressed()) {
//                System.out.println("- " + suppressed.getMessage());
//            }
//        }
        try {
            exceptionTest3();
        } catch (Exception e) {
            System.out.println("Main: catch: " + e.getMessage());
        }
    }
    static void exceptionTest() {
        RuntimeException suppressedException = null;
        try {
            System.out.println("exceptionTest: Начало Try");
            suppressedException = new RuntimeException("exceptionTest: Ошибка в Try");
            throw suppressedException;
        } finally {
            System.out.println("exceptionTest: Начало Finally");
            RuntimeException mainException = new RuntimeException("exceptionTest: Ошибка в Finally");
            mainException.addSuppressed(suppressedException != null ? suppressedException : null);
            throw mainException;
        }
    }
    static void exceptionTest2() throws Exception {
        try (TestResource res = new TestResource()) {
            throw new RuntimeException("exceptionTest2: Ошибка в try");
        } catch (RuntimeException e) {
            throw new RuntimeException("exceptionTest2: Ошибка в catch");
        }
    }
    static void exceptionTest3() throws Exception {
        try (TestResource resource = new TestResource()) {
            System.out.println("exceptionTest3: try is OK");
        } catch (Exception e) {
//            System.out.println("exceptionTest3: catch get exception: " + e.getMessage());
//            for (StackTraceElement element : e.getStackTrace()) {
//                System.out.println(element.getMethodName());
//            }
            if (!e.getStackTrace()[0].getMethodName().equals("close")) {
                throw e;
            }
        }
    }
    static class TestResource implements AutoCloseable {

        @Override
        public void close() throws Exception {
            throw new Exception("Ошибка в Close");
        }
    }
}
