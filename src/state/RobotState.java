package state;

import controller.RobotController;
import java.util.Set;

public interface RobotState {
    void handleInput(Integer keys, RobotController context);

    void updateSensors(int distance, RobotController context);
}
