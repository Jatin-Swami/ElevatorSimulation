package ElevatorSimulation;

import java.util.Scanner;

public class ElevatorSimulation {
    public static void main(String[] args) throws InterruptedException {
        Elevator elevator = new Elevator();
        elevator.callElevator(0,3);
        elevator.callElevator(1,3);
        elevator.callElevator(3,7);
        elevator.callElevator(4,6);
        elevator.start();
    }
}
