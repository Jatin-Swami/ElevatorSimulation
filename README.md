# Java Elevator Simulation

A command-line application written in Java that simulates the logic and movement of a single elevator in a building.

## Description

This project simulates the behavior of an elevator servicing requests across multiple floors. The elevator follows a scanning algorithm, moving in one direction to service all requests in its path before reversing. The simulation prints the elevator's status, movement, and stops to the console.

## Features

* **Floor Range:** The elevator operates in a building with floors 0 to 10.
* **Request Handling:** Capable of handling multiple elevator calls, where each call has a starting floor and a destination floor.
* **State Management:** The elevator has three states: `UP`, `DOWN`, and `IDLE`.
* **Simulated Time:** Uses `Thread.sleep()` to mimic the time it takes for the elevator to travel between floors and to stop for passengers.
* **Efficient Pathing:** The elevator picks up passengers on its current path and registers their destinations without needing to stop and reverse immediately.
* **Automatic Shutdown:** The simulation concludes and prints a final message once all requests have been successfully serviced.

## How It Works

The simulation is centered around the `Elevator` class.

1.  **Request Queue:** Requests are added via the `callElevator(start, end)` method and are stored in a `Map` where the key is the pickup floor and the value is a list of destinations.
2.  **Movement Logic:** The elevator starts by moving `UP`. It continues in one direction until it has no more pickups or drop-offs in that direction.
3.  **Processing Floors:** At each floor, the elevator performs two checks:
    * It drops off passengers if the current floor is a registered destination.
    * It picks up passengers by adding their destination floors to the list of stops if a call was made from that floor.
4.  **Direction Change:** The elevator reverses its direction when it reaches the top or bottom floor, or when it has no more scheduled stops in its current direction but there are pending requests in the opposite direction.
5.  **Completion:** Once the request map is empty and there are no more destinations to stop at, the elevator's state changes to `IDLE` and the program terminates.

## Tech Stack

* **Language:** Java

## How to Run

You will need the Java Development Kit (JDK) installed on your machine.

1.  **Clone the repository:**
    ```sh
    git clone [https://github.com/your-username/your-repository-name.git](https://github.com/your-username/your-repository-name.git)
    ```

2.  **Navigate to the source directory:**
    ```sh
    cd your-repository-name/ElevatorSimulation
    ```

3.  **Compile the Java files:**
    ```sh
    javac *.java
    ```

4.  **Run the simulation:**
    ```sh
    java ElevatorSimulation.ElevatorSimulation
    ```

The program will start, and you will see the elevator's movements printed to the console based on the pre-defined calls in `ElevatorSimulation.java`.

## Example Usage

The `main` method in `ElevatorSimulation.java` initializes the simulation with a set of hardcoded requests:

```java
public static void main(String[] args) throws InterruptedException {
    Elevator elevator = new Elevator();
    elevator.callElevator(0,3); //
    elevator.callElevator(1,3); //
    elevator.callElevator(3,7); //
    elevator.callElevator(4,6); //
    elevator.start(); //
}
