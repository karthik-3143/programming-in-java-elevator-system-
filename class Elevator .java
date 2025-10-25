class Elevator {
 int currentFloor;
 int minFloor;
 int maxFloor;
 Elevator(int minFloor, int maxFloor) {
 this.minFloor = minFloor;
 this.maxFloor = maxFloor;
 this.currentFloor = 0; // starting at ground floor
 }
 void moveUp() {
 if (currentFloor < maxFloor) {
 currentFloor++;
 System.out.println("Elevator moved up to floor: " + currentFloor);
 } else {
 System.out.println("Already at top floor.");
 }
 }
 void moveDown() {
 if (currentFloor > minFloor) {
 currentFloor--;
 System.out.println("Elevator moved down to floor: " + currentFloor);
 } else {
 System.out.println("Already at ground floor.");
 }
 }
 void goToFloor(int floor) {
 if (floor >= minFloor && floor <= maxFloor) {
 while (currentFloor < floor) moveUp();
 while (currentFloor > floor) moveDown();
 } else {
 System.out.println("Invalid floor request.");
 }
}
 }