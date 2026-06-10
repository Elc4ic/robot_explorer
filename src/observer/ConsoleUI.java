package observer;

public class ConsoleUI implements RobotObserver {
    @Override
    public void onTelemetryUpdate(int speedLeft, int speedRight, String direction) {
        System.out.printf("[ТЕЛЕМЕТРИЯ] Направление: %s | Скорость: Л=%d, П=%d\n",
            direction, speedLeft, speedRight);
    }

    @Override
    public void onPositionUpdate(double robotX, double robotY, double heading) {
        System.out.println("Позиция: x=" + robotX + " y=" + robotY + " h=" + heading);
    }

    @Override
    public void onObstacleDetected(double wallX, double wallY) {
//        System.out.println("Позиция стены: x=" + wallX + " y=" + wallY);
    }

    @Override
    public void onStateChanged(String stateName) {
        System.out.println(">>> СМЕНА СОСТОЯНИЯ: " + stateName);
        if (stateName.equals("AVOIDING_OBSTACLE")) {
            System.out.println("!!! СТЕНА !!! Включаю красный цвет и разворот!");
        }
    }

}
