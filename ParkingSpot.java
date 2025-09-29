package parkinglot;

public class ParkingSpot {
  private final VehicleSize spotSize;
  private final String spotId;

  private Vehicle parkedVehicle;

  public ParkingSpot(VehicleSize spotSize, String spotId) {
    this.spotSize = spotSize;
    this.spotId = spotId;
    this.parkedVehicle = null;
  }

  public String getSpotId() {
    return spotId;
  }

  public VehicleSize getSpotSize() {
    return spotSize;
  }
  
  public boolean isFree() {
    return this.parkedVehicle == null;
  }

  public void park(Vehicle vehicle) {
    if (!isFree())
      throw new IllegalStateException("Parking Spot is already occupied");
    
    if (!vehicle.getSize().equals(spotSize))
      throw new IllegalArgumentException(
        "Vehicle size does not match parking spot size"
      );
    
    this.parkedVehicle = vehicle;
  }

  public void vacate() {
    this.parkedVehicle = null;
  }
}
