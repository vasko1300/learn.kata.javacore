package ru.vasko1300.CoreModules;

public class K3_2_7_getConnectionWithTWR {
    static int positionX = 0;
    static int positionY = 0;

    public static void main(String[] args) {

        RobotConnectionManager rcm = new RCM();
        try {
            moveRobot(rcm, 3, 5);
        } catch (RobotConnectionException e) {
            System.out.println("Connection failed");
        } catch (NullPointerException e) {
            System.out.println("- " + e.getMessage());
        }

    }
    public static void moveRobot(RobotConnectionManager robotConnectionManager, int toX, int toY) throws K3_2_6_getConnection.RobotConnectionException {
        if (robotConnectionManager == null) {
            throw new RobotConnectionException("RCM cannot be null");
        }
        final int MAX_ATTEMPTS = 3;
        for (int i = 1; i <= MAX_ATTEMPTS; i++) {
            System.out.printf("moveRobot attempt number %d:\n", i);
            try(RobotConnection rc = robotConnectionManager.getConnection()) {
                rc.moveRobotTo(toX, toY);
                return;
            } catch (RobotConnectionException e) {
                if (i == MAX_ATTEMPTS && !e.getStackTrace()[0].getMethodName().equals("close")) {
                    throw e;
                }
                System.out.println(e.getMessage());
            }
        }
    }
    static class RCM implements RobotConnectionManager {
        @Override
        public RobotConnection getConnection() throws RobotConnectionException {
            RobotConnection rc = new RC();
            System.out.println("- Connection established by getConnection");
            return rc;
        }
    }
    static class RC implements RobotConnection, AutoCloseable {
        private static int attempt = 0;
        RC() {
            attempt++;
            System.out.printf("- Trying to create connection... (attempt %d)\n", attempt);
            if (attempt < 3) {
                throw new RobotConnectionException("- Connection failed");
            }
            System.out.println("- Attempt # " + attempt + " is successful");
        }
        @Override
        public void moveRobotTo(int x, int y) throws RobotConnectionException {
            positionX = x;
            positionY = y;
            System.out.println("Robot has moved");
        }

        @Override
        public void close() throws RobotConnectionException {
            System.out.println("Connection Closed");
        }
    }
    public interface RobotConnection extends AutoCloseable {
        void moveRobotTo(int x, int y) throws RobotConnectionException;
        @Override
        void close() throws RobotConnectionException;
    }
    public interface RobotConnectionManager {
        RobotConnection getConnection() throws RobotConnectionException;
    }
    public static class RobotConnectionException extends RuntimeException {
        public RobotConnectionException(String message) {
            super(message);
        }
        public RobotConnectionException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
