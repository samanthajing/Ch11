public class Elevator {
	private int totalFloor;
	private int currentFloor;
	private int topFloor;
	
	public Elevator(int topFloor) {
		this.topFloor = topFloor;
		currentFloor = 1;
		totalFloor = 0;
	}
	public int getCurrentFloor() {
		return currentFloor;
	}
	public int getFloorsTravelled() {
		return totalFloor;
	}
	public boolean goTo(int floor) {
		if (1<=floor && floor<=topFloor && floor!=currentFloor) {
			totalFloor += Math.abs(floor-currentFloor);
			currentFloor = floor;
			return true;
		} else {
			return false;
		}
	}
	public String toString() {
		return "Floor " + currentFloor + " of " + topFloor;
	}
}
