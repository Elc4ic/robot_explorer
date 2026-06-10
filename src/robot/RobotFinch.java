package robot;

import finch.Finch;
import state.ExploringState;
import state.RobotState;

public class RobotFinch implements Robot {
    Finch finch = new Finch();

    @Override
    public int getCompass() {
        return finch.getCompass();
    }

    @Override
    public int getDistance() {
        return finch.getDistance();
    }

    @Override
    public void setMotors(double leftSpeed, double rightSpeed) {
        finch.setMotors(leftSpeed, rightSpeed);
    }

    @Override
    public void setBeak(int red, int green, int blue) {
        finch.setBeak(red, green, blue);
    }

    @Override
    public void playNote(int note, double beats) {
        finch.playNote(note, beats);
    }

    @Override
    public void pause(double numSeconds) {
        finch.pause(numSeconds);
    }

    @Override
    public void setTurn(String direction, double angle, double speed) {
        finch.setTurn(direction, angle, speed);
    }
}
