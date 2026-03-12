package com.kriss;

public class Rover {

    private int x;
    private int y;
    private Direction direction;

    public enum Direction {
        N, E, S, W;

        public Direction turnRight() {
            return values()[(ordinal() + 1) % 4];
        }

        public Direction turnLeft() {
            return values()[(ordinal() + 3) % 4];
        }
    }

    public Rover(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void execute(String commands) {
        for (char cmd : commands.toCharArray()) {
            switch (cmd) {
                case 'F' -> moveForward();
                case 'B' -> moveBackward();
                case 'R' -> direction = direction.turnRight();
                case 'L' -> direction = direction.turnLeft();
            }
        }
    }

    private void moveForward() {
        switch (direction) {
            case N -> y++;
            case E -> x++;
            case S -> y--;
            case W -> x--;
        }
    }

    private void moveBackward() {
        switch (direction) {
            case N -> y--;
            case E -> x--;
            case S -> y++;
            case W -> x++;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Direction getDirection() { return direction; }
}
