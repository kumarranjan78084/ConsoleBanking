package domain;

import java.time.LocalDateTime;

public class Transection {

    private String id;
    private String customerId;
    private TransectionType type;
    private Double amount;
    private LocalDateTime timeStamp;


    public Transection(String id, String customerId, TransectionType type, Double amount, LocalDateTime timeStamp) {
        this.id = id;
        this.customerId = customerId;
        this.type = type;
        this.amount = amount;
        this.timeStamp = timeStamp;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public TransectionType getType() {
        return type;
    }

    public void setType(TransectionType type) {
        this.type = type;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
