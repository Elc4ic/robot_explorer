package state;

import controller.RobotController;
import finch.Finch;

import java.awt.event.KeyEvent;
import java.util.Set;

import static java.awt.event.KeyEvent.*;
import static java.awt.event.KeyEvent.VK_D;

public class ExploringState implements RobotState {
    @Override
    public void handleInput(Integer key, RobotController context) {
        var finch = context.getFinch();
        switch (key) {
            case VK_A:
                context.turn("L");
                break;
            case VK_D:
                context.turn("R");
                break;
            case VK_W:
                context.move("F");
                break;
            case VK_S:
                context.move("B");
                break;
            default:
                context.stop();
        }
    }

    @Override
    public void updateSensors(int distance, RobotController context) {
        if (distance > 0 && distance < 3) {
            context.setState(new AvoidingState());
        }
    }
}
