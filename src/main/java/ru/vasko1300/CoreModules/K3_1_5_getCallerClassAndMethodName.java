package ru.vasko1300.CoreModules;

public class K3_1_5_getCallerClassAndMethodName {
    public static void main(String[] args) {
        System.out.println(getCallerClassAndMethodName());
        anotherMethod();
    }

    private static void anotherMethod() {
        System.out.println(getCallerClassAndMethodName());
    }

    public static String getCallerClassAndMethodName() {
        String callerClassAndMethodName = null;
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            if (e.getStackTrace().length < 3) {
                return null;
            } else {
                callerClassAndMethodName = e.getStackTrace()[2].getClassName() + "#" + e.getStackTrace()[2].getMethodName();

            }
        }
        return callerClassAndMethodName;
    }
}
