package parkinglot;

public class Ticket {
  private final String ticketId;
  private final Customer customer;
  private final ParkingSpot parkingSpot;

  public Ticket(
    String ticketId,
    Customer customer,
    ParkingSpot parkingSpot
  ) {
    this.ticketId = ticketId;
    this.customer = customer;
    this.parkingSpot = parkingSpot;
  }

  public String getTicketId() {
    return ticketId;
  }

  public Customer getCustomer() {
    return customer;
  }

  public ParkingSpot getParkingSpot() {
    return parkingSpot;
  }
}
