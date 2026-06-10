package observer;

public interface RobotObserver {
    void onTelemetryUpdate(int speedLeft, int speedRight, String direction);
    void onPositionUpdate(double robotX, double robotY, double heading);
    void onObstacleDetected(double wallX, double wallY);
    void onStateChanged(String stateName);
}
