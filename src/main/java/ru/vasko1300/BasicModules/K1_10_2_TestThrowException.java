package ru.vasko1300.BasicModules;

public class K1_10_2_TestThrowException {
    public static void main(String[] args){
        try {
            Exception exc = new Exception("Хьюстон, у нас проблема!");
            testThrowException(exc);
        } catch (Exception exc){
            System.err.println("error");
        }
    }
    static void testThrowException(Exception e) throws Exception{
        throw e;
    }
}
