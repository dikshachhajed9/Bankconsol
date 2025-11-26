package domain;

public class Account {
    private String accountNumber;
    private String customerId;
    private Double balance;
    private String AccountType;

    public Account(String accountNumber, String accountType, double balance, String customerId) {
        this.accountNumber = accountNumber;
        this.AccountType = accountType;   // FIXED
        this.balance = balance;           // FIXED
        this.customerId = customerId;     // FIXED
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return AccountType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }
}

