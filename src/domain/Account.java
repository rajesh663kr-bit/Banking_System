package domain;

public class Account {
    private String accountNumber;
    private double balance;
    private String accountType;
    private String CustomerId;
    private String Email;
    private String Name;

    public Account(String accountNumber, String accountType, double balance, String customerId , String Email, String Name) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        CustomerId = customerId;
        this.Email = Email;
        this.Name = Name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerId() {
        return CustomerId;
    }
    public String getEmail() {
        return Email;
    }
    public String getName() {
        return Name;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setCustomerId(String customerId) {
        CustomerId = customerId;
    }
}
