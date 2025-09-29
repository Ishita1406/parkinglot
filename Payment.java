package parkinglot;

public class Payment {
  private final double amount;
  private final String paymentMethod;
  private final String transactionId;
  private final Ticket ticket;

  public Payment(
    double amount,
    String paymentMethod,
    String transactionId,
    Ticket ticket
  ) {
    this.amount = amount;
    this.paymentMethod = paymentMethod;
    this.transactionId = transactionId;
    this.ticket = ticket;
  }

  public double getAmount() {
    return amount;
  }

  public String getPaymentMethod() {
    return paymentMethod;
  }

  public String getTransactionId() {
    return transactionId;
  }

  public Ticket getTicket() {
    return ticket;
  }
}
