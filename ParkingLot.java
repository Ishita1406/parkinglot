package parkinglot;

import java.util.List;

public class ParkingLot {
  public static void main(String[] args) {
    Gate entry = new Gate("Gate A", "Gate A", GateType.ENTRY);
    new Floor(List.of(
      entry,
      new Gate("Gate B", "Gate B", GateType.EXIT),
      new Gate("Gate C", "Gate C", GateType.EXIT)
    ), List.of(
      new ParkingSpot(VehicleSize.LARGE, "Spot 1"),
      new ParkingSpot(VehicleSize.LARGE, "Spot 2"),
      new ParkingSpot(VehicleSize.LARGE, "Spot 3")
    ));

    Customer customer = new Customer(
      new Vehicle("L4RG3C4R", VehicleSize.LARGE) {}
    );

    TicketGenerator generator = TicketGenerator.getInstance();
    Ticket ticket = generator.generateTicket(entry, customer);

    customer.receiveTicket(ticket);
    customer.leaveParkingLot(ticket);
  }
}
