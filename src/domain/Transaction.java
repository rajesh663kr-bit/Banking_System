package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String id;
    private String accountNumber;
    private double balance;
    private LocalDateTime timeStamp;
    private Type type;
    private String Notes;

    public Transaction(String accountNumber, double balance, String id, String notes, LocalDateTime timeStamp, Type type) {
        this.accountNumber = accountNumber;

        this.balance = balance;
        this.id = id;
        Notes = notes;
        this.timeStamp = timeStamp;
        this.type = type;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getId() {
        return id;
    }

    public String getNotes() {
        return Notes;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public Type getType() {
        return type;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNotes(String notes) {
        Notes = notes;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void setType(Type type) {
        this.type = type;
    }
}
