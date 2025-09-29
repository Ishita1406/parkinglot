package parkinglot;

import java.util.List;

public class Floor {
  private final List<Gate> gates;
  private final List<ParkingSpot> parkingSpots;

  public Floor(List<Gate> gates, List<ParkingSpot> parkingSpots) {
    this.gates = gates;
    this.parkingSpots = parkingSpots;

    for (Gate gate: gates) {
      gate.setFloor(this);
    }
  }

  public List<Gate> getGates() {
    return gates;
  }

  public List<ParkingSpot> getParkingSpots() {
    return parkingSpots;
  }
}
