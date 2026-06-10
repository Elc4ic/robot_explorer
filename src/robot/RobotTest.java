package robot;

import state.AvoidingState;
import state.ExploringState;
import state.RobotState;

import java.util.Objects;

public class RobotTest implements Robot {
    private final int[][] grid;
    private int x;
    private int y;
    private int direction = 0;

    private static final int[][] DIRS = {
        {-1, 0},
        {0, 1},
        {1, 0},
        {0, -1}
    };

    public RobotTest(int[][] room, int x, int y) {
        grid = room;
        this.x = x;
        this.y = y;
    }

    @Override
    public int getCompass() {
        return direction * 90;
    }

    @Override
    public int getDistance() {
        int X = DIRS[direction][0];
        int Y = DIRS[direction][1];
        var i = 1;
        try {
            while (grid[x + X * i][y + Y * i] != 0) {
                i++;
            }
            return i;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void setMotors(double leftSpeed, double rightSpeed) {
        if (leftSpeed == 0 && rightSpeed == 0) return;
        if (leftSpeed == rightSpeed) {
            int xx = x + DIRS[direction][0];
            int yy = y + DIRS[direction][1];

            if (xx < 0 || xx >= grid.length ||
                yy < 0 || yy >= grid[0].length ||
                grid[xx][yy] == 0
            ) {
                return;
            }
            this.x = xx;
            this.y = yy;
        } else if (leftSpeed > rightSpeed) {
            direction = (direction + 1) % 4;
        } else if (leftSpeed < rightSpeed) {
            direction = (direction + 3) % 4;
        }
    }

    @Override
    public void setBeak(int red, int green, int blue) {
        System.out.println("Played beak (" + red + " " + green + " " + blue + ")");
    }

    @Override
    public void playNote(int note, double beats) {
        System.out.println("Played note (" + note + " " + beats + ")");
    }

    @Override
    public void pause(double numSeconds) {
        System.out.println("Pause: " + numSeconds + " sec");
    }

    @Override
    public void setTurn(String direction, double angle, double speed) {
        if (Objects.equals(direction, "R")) {
            this.direction = (this.direction + 1) % 4;
        } else {
            this.direction = (this.direction + 3) % 4;
        }
    }
}
