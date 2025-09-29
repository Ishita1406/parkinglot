package parkinglot;

public class SpotFinder {
  private static SpotFinder instance;
  private SpotFinder() {
    if (instance != null)
      throw new IllegalStateException("Instance already exists!");
    
    instance = this;
  }

  public static SpotFinder getInstance() {
    if (instance == null) new SpotFinder();
    return instance;
  }

  public static ParkingSpot findSpot(Gate gate, Vehicle vehicle) {
    Floor floor = gate.getFloor();

    for (ParkingSpot spot: floor.getParkingSpots())
      if (
        spot.isFree() &&
        spot.getSpotSize().equals(vehicle.getSize())
      )
        return spot;
    
    return null;
  }
}
