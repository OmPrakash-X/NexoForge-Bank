package models;

import java.io.Serializable;
import java.time.*;
import java.time.format.*;
import utils.Colors;

public class Transaction implements Serializable {
    private String transactionId;
    private String type;
    private double amount;
    private String timestamp;
    private String status;
    private String details;

    public Transaction(String type, double amount, String status, String details) {
        this.transactionId = "TXN" + System.currentTimeMillis();
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"));
        this.status = status;
        this.details = details;
    }

    public String toString() {
        String statusColor = status.equals("SUCCESS") ? Colors.BRIGHT_GREEN : Colors.BRIGHT_RED;
        return String.format("    │ %s │ %-12s │ %s₹%-9.2f%s│ %s%-8s%s │ %s",
            timestamp, type, Colors.BRIGHT_YELLOW, amount, Colors.RESET, 
            statusColor, status, Colors.RESET, details);
    }
}