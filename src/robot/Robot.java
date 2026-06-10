package robot;

import state.RobotState;

public interface Robot {
    int getCompass();

    int getDistance();

    void setMotors(double leftSpeed, double rightSpeed);

    void setBeak(
        int red,
        int green,
        int blue
    );

    void playNote(
        int note,
        double beats
    );

    void pause(
        double numSeconds
    );

    void setTurn(
        String direction,
        double angle,
        double speed
    );
}
