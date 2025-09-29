package parkinglot;

public class Gate {
  private final String gateId;
  private final String gateName;
  private final GateType gateType;
  private Floor floor;

  public Gate(
    String gateId,
    String gateName,
    GateType gateType
  ) {
    this.gateId = gateId;
    this.gateName = gateName;
    this.gateType = gateType;
    this.floor = null;
  }

  public String getGateId() {
    return gateId;
  }

  public String getGateName() {
    return gateName;
  }

  public GateType getGateType() {
    return gateType;
  }

  public Floor getFloor() {
    return floor;
  }

  public void setFloor(Floor floor) {
    this.floor = floor;
  }
}
