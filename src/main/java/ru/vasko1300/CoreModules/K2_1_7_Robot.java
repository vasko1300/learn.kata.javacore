package ru.vasko1300.CoreModules;

public class K2_1_7_Robot {
    public static void main(String[] args) {
        Robot robot = new Robot(Direction.DOWN, 0, 0);
        int toX = 3;
        int toY = -2;
        moveRobot(robot, toX, toY);
        System.out.println(robot.getDirection() + " " + robot.getX() + " " + robot.getY());
    }

    public static void moveRobot(Robot robot, int toX, int toY) {
        if (toX > robot.getX()) {
            while (!robot.getDirection().equals(Direction.RIGHT)) {
                robot.turnRight();
            }
        } else if (toX < robot.getX()) {
            while (!robot.getDirection().equals(Direction.LEFT)) {
                robot.turnLeft();
            }
        }
        while (robot.getX() != toX) {
            robot.stepForward();
        }
        if (toY > robot.getY()) {
            while (!robot.getDirection().equals(Direction.UP)) {
                robot.turnRight();
            }
        } else {
            while (!robot.getDirection().equals(Direction.DOWN)) {
                robot.turnLeft();
            }
        }
        while (robot.getY() != toY) {
            robot.stepForward();
        }
    }

    public static class Robot {
        Direction direction;
        int x;
        int y;

        Robot(Direction direction, int x, int y) {
            this.direction = direction;
            this.x = x;
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void turnLeft() {
            switch (this.getDirection()) {
                case UP -> this.direction = Direction.LEFT;
                case RIGHT -> this.direction = Direction.UP;
                case DOWN -> this.direction = Direction.RIGHT;
                case LEFT -> this.direction = Direction.DOWN;
            }
        }

        public void turnRight() {
            switch (this.getDirection()) {
                case UP -> this.direction = Direction.RIGHT;
                case RIGHT -> this.direction = Direction.DOWN;
                case DOWN -> this.direction = Direction.LEFT;
                case LEFT -> this.direction = Direction.UP;
            }
        }

        public void stepForward() {
            switch (this.getDirection()) {
                case UP -> y++;
                case RIGHT -> x++;
                case DOWN -> y--;
                case LEFT -> x--;
            }
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}
