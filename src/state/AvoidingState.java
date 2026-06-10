package state;

import controller.RobotController;

import java.util.Set;

public class AvoidingState implements RobotState {
    private boolean isAvoiding = false;

    @Override
    public void handleInput(Integer key, RobotController context) {
    }

    @Override
    public void updateSensors(int distance, RobotController context) {
        if (!isAvoiding) {
            performAvoidance(context);
        }
    }

    private void performAvoidance(RobotController context) {
        var finch = context.getFinch();

        finch.setBeak(255, 0, 0);

        finch.playNote(440, 500);
        finch.playNote(330, 500);
        finch.pause(1);

        finch.setTurn("R", 90, 40);
        finch.setBeak(0, 255, 0);

        context.setState(new ExploringState());
    }
}