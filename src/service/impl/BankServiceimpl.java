package service.impl;

import domain.Account;
import domain.Customer;
import domain.Transaction;
import exception.AccountNotFound;
import exception.InsufficentFund;
import exception.ValidationExcepation;
import repository.AccountRepository;
import repository.CustomerRepsoitory;
import repository.TransactionRepository;
import service.BankService;
import domain.type;
import util.Validation;

import javax.security.auth.login.AccountNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


public class BankServiceimpl implements BankService {

     private final AccountRepository accountRepository=new AccountRepository();
     private final TransactionRepository tranctionRepository=new TransactionRepository();
    private final CustomerRepsoitory customerRepsoitory =new CustomerRepsoitory();


    private  final Validation<String> validateName=name-> {
        if (name == null || name.isBlank()) throw new ValidationExcepation("Name is not present");
    };

    private final Validation<String> validateEmail = email -> {
        if (email == null || !email.contains("@")) throw new ValidationExcepation("Email is required");
    };

    private final Validation<String> validateType = type -> {
        if (type == null || !(type.equalsIgnoreCase("SAVINGS") || type.contains("CURRENT")))
            throw new ValidationExcepation("Type must be SAVINGS or CURRENT");
    };

    private final Validation<Double> validateAmountPositive = amount -> {
        if (amount == null || amount < 0)
            throw new ValidationExcepation("Please enter valid amount");
    };


    @Override
    public String openAccount(String Name, String email, String accountType) {
        validateName.validate(Name);
        validateEmail.validate(email);
        validateType.validate(accountType);
        String customerId= UUID.randomUUID().toString();
        //create customer;
        Customer c=new Customer(customerId, Name, email);
        customerRepsoitory.save(c);

        //Change Later -->10+1=AC11
        //String accountNumber=UUID.randomUUID().toString();
        String accountNumber = getString();
        Account account =new Account(accountNumber,accountType,(double) 0,customerId);
        //Save
        accountRepository.save(account);


        return accountNumber;
    }

    @Override
    public List<Account> listAccount() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {
        validateAmountPositive.validate(amount);
        Account account=accountRepository.findByNumber(accountNumber)
                .orElseThrow(()->new AccountNotFound("Account not found"+accountNumber));
                account.setBalance(Double.valueOf(account.getBalance()+amount));


        Transaction transaction=new Transaction(account.getAccountNumber(),amount,UUID.randomUUID().toString(),note, LocalDateTime.now(),type.DEPOSIT);
        tranctionRepository.add(transaction);

    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        validateAmountPositive.validate(amount);
        Account account=accountRepository.findByNumber(accountNumber)
                .orElseThrow(()->new RuntimeException("Account not found"+accountNumber));
        if(account.getBalance().compareTo(amount)<0)
            throw new InsufficentFund("Insufficent Balance");
        account.setBalance(Double.valueOf(account.getBalance()-amount));


        Transaction transaction=new Transaction(account.getAccountNumber(),amount,UUID.randomUUID().toString(),note, LocalDateTime.now(),type.WITHDRAW);
        tranctionRepository.add(transaction);


    }

    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String note) {
        validateAmountPositive.validate(amount);
        if (fromAcc.equals(toAcc))
        throw new RuntimeException("Cannot transfer to your own account");
        Account from = accountRepository.findByNumber(fromAcc)
                .orElseThrow(() -> new AccountNotFound("Account not found: " + fromAcc));
        Account to = accountRepository.findByNumber(toAcc)
                .orElseThrow(() -> new AccountNotFound("Account not found: " + toAcc));
        if (from.getBalance().compareTo(amount) < 0)
            throw new InsufficentFund("Insufficient Balance");

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        tranctionRepository.add(new Transaction(from.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), type.TRANSFER_OUT));
        tranctionRepository.add(new Transaction(to.getAccountNumber(),
                amount, UUID.randomUUID().toString(), note,
                LocalDateTime.now(), type.TRANSFER_IN));


    }

    @Override
    public List<Transaction> getStatement(String account) {

        return tranctionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimestamp))
                .collect(Collectors.toList());
    }

    @Override
    public  List<Account>  searchAccountByCustomerName(String q) {
        String  query=(q==null)?"":q.toLowerCase();
        List<Account>result=new ArrayList<>();
        for(Customer c:customerRepsoitory.findAll()){
            if(c.getName().toLowerCase().contains(query))
            result.addAll(accountRepository.findByCustomerId(c.getId()));
        }
        result.sort(Comparator.comparing(Account::getAccountNumber));

        return  result;

    }


    private String getString() {
        int size=accountRepository.findAll().size()+1;
        String accountNumber=String.format("AC%06d",size);
        return accountNumber;
    }
}
