package controller;

import observer.RobotObserver;
import robot.Robot;
import state.ExploringState;
import state.RobotState;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class RobotController {
    private final Robot finch;
    private List<RobotObserver> observers = new ArrayList<>();
    RobotState state = new ExploringState();

    private double robotX = 250.0;
    private double robotY = 250.0;
    private double heading = 0;

    public RobotController(Robot robot) {
        finch = robot;
        startSensorLoop();
    }

    public Robot getFinch() {
        return finch;
    }

    public void setState(RobotState state) {
        this.state = state;
    }

    public void addObserver(RobotObserver obs) {
        observers.add(obs);
    }

    public void processKey(Integer key) {
        state.handleInput(key, this);
    }

    public void move(String direction) {
        var n = 1;
        if (direction.equals("B")) n = -1;
        finch.setMotors(n * 100, n * 100);

        heading = finch.getCompass();

        double step = 2.0 * n;
        robotX += Math.sin(Math.toRadians(heading)) * step;
        robotY -= Math.cos(Math.toRadians(heading)) * step;

        notifyPositionUpdate();
    }

    public void turn(String direction) {
        if (direction.equals("R")) finch.setTurn("R", 90, 50);
        else finch.setTurn("L", 90, 50);
        heading = finch.getCompass();
        notifyPositionUpdate();
    }

    public void stop() {
        finch.setMotors(0, 0);
    }

    private void notifyPositionUpdate() {
        for (RobotObserver obs : observers) {
            obs.onPositionUpdate(robotX, robotY, heading);
        }
    }

    private void startSensorLoop() {
        new Thread(() -> {
            while (true) {
                int distance = finch.getDistance();

                if (distance > 0 && distance < 10) {
                    double wallX = robotX + Math.sin(Math.toRadians(heading)) * distance * 10;
                    double wallY = robotY - Math.cos(Math.toRadians(heading)) * distance * 10;
                    for (RobotObserver obs : observers) obs.onObstacleDetected(wallX, wallY);
                }

                state.updateSensors(distance, this);

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                }
            }
        }).start();
    }
}