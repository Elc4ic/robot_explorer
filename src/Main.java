import controller.RobotController;
import observer.ConsoleUI;
import robot.RobotTest;

void main() {
    int[][] roomGrid = new int[200][200];

    for (int i = 0; i < 200; i++) {
        for (int j = 0; j < 200; j++) {
            if (i == 0 || i == roomGrid.length - 1 ||
                j == 0 || j == roomGrid.length - 1) {
                roomGrid[i][j] = 0;
            } else {
                roomGrid[i][j] = 1;
            }
        }
    }

    var robot = new RobotTest(roomGrid, 100, 100);
    var controller = new RobotController(robot);

    ConsoleUI console = new ConsoleUI();
    Window window = new Window(controller);



    controller.addObserver(console);
    controller.addObserver(window);

    System.out.println("Робот готов! Кликните по окну с картой и используйте WASD.");
}
