package parkinglot;

public class Customer {
  private final Vehicle vehicle;

  public Customer(Vehicle vehicle) {
    this.vehicle = vehicle;
  }

  public Vehicle getVehicle() {
    return vehicle;
  }

  public void receiveTicket(Ticket ticket) {
    ParkingSpot spot = ticket.getParkingSpot();
    spot.park(vehicle);
  }

  public void leaveParkingLot(Ticket ticket) {
    ParkingSpot spot = ticket.getParkingSpot();
    spot.vacate();
  }
}
