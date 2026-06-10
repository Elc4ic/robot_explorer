package state;

import controller.RobotController;

public interface RobotState {
    void handleInput(Integer keys, RobotController context);

    void updateSensors(int distance, RobotController context);
}
