package ElevatorSimulation;

import java.util.*;

class Elevator {

    private static final int minFloor = 0;
    private static final int maxFloor = 10;
    private static final int processingTime = 800;
    private int currentFloor;
    private Direction currentDirection;
    private final Map<Integer, List<Integer>> requests;
    private final Boolean[] currentFloorDestinations;


    public Elevator() {
        this.currentFloor = 0;
        this.currentDirection = Direction.UP;
        this.requests = new HashMap<>();
        this.currentFloorDestinations = new Boolean[11];
        Arrays.fill(this.currentFloorDestinations, false);
    }

    public void start() throws InterruptedException {
        currentDirection = Direction.UP;
        do {
            System.out.println("--------");
            processFloor(currentFloor);
            System.out.println("--------");
        } while (currentDirection != Direction.IDLE);
        System.out.println("No more requests!");
    }

    public void callElevator(int start, int end) {
        if(isInvalidFloor(start) || isInvalidFloor(end) || start == end) {
            System.out.println("Invalid request!");
            return;
        }
        if(requests.containsKey(start)) {
            requests.get(start).add(end);
        }
        else {
            requests.put(start, new ArrayList<>());
            requests.get(start).add(end);
        }
    }

    public boolean isInvalidFloor(int floor) {
        return floor < minFloor || floor > maxFloor;
    }

    public void processFloor(int floor) throws InterruptedException {
        if(currentFloorDestinations[floor]) {
            System.out.println("Elevator stopping at floor " + floor);
            currentFloorDestinations[floor] = false;
            Thread.sleep(2000);
        }
        if(requests.containsKey(floor)) {
            requests.get(floor).forEach(destinationFloor -> currentFloorDestinations[destinationFloor] = true);
            requests.remove(floor);
        }
        moveElevator();
    }

    public void moveElevator() throws InterruptedException {
        if(!Arrays.asList(currentFloorDestinations).contains(true) && requests.isEmpty()) {
            currentDirection = Direction.IDLE;
            return;
        }
        else if(isInvalidFloor(currentFloor + 1)) {
            currentDirection = Direction.DOWN;
        }
        else if(isInvalidFloor(currentFloor - 1)) {
            currentDirection = Direction.UP;
        }
        switch(currentDirection) {
            case UP: {
                moveUp();
                break;
            }
            case DOWN: {
                moveDown();
                break;
            }
            default: {
                System.out.println("Elevator malfunctioned");
            }
        }
    }

    private void moveUp() throws InterruptedException {
        currentFloor++;
        System.out.println("Elevator moving up to " + currentFloor);
        Thread.sleep(processingTime);
    }

    private void moveDown() throws InterruptedException {
        currentFloor--;
        System.out.println("Elevator moving down to " + currentFloor);
        Thread.sleep(processingTime);
    }
}
