package parkinglot;

public class TicketGenerator {
  private int counter;

  private static TicketGenerator instance;
  private TicketGenerator() {
    if (instance != null)
      throw new IllegalStateException("Instance already exists!");

    this.counter = 0;
    instance = this;
  }

  public static TicketGenerator getInstance() {
    if (instance == null) new TicketGenerator();
    return instance;
  }

  public Ticket generateTicket(Gate entryGate, Customer customer) {
    String ticketId = "Ticket-" + (++counter);
    Vehicle vehicle = customer.getVehicle();
    ParkingSpot spot = SpotFinder.findSpot(entryGate, vehicle);
    
    return new Ticket(ticketId, customer, spot);
  }
}
