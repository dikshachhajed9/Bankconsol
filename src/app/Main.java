package app;

import service.BankService;
import service.impl.BankServiceimpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        BankService bankService=new BankServiceimpl();
        System.out.println("Welcome to Diksha Bank");
        Boolean running=true;
        while(running){
            System.out.println("""
                    1. Open Account
                    2. Depsoit 
                    3.Withdraw
                    4.Transfer
                    5.Account Statement
                    6.List Account
                    7.Search Account by Customer Name
                    0.Exit
                    """);
            System.out.println("Choose");
            String choice=scanner.nextLine().trim();
            System.out.println("Choice"+choice);

            switch (choice){
                case "1"->openAccount(scanner,bankService);
                case "2"->depsoit(scanner,bankService);
                case "3"->withdraw(scanner,bankService);
                case "4"->transfer(scanner,bankService);
                case "5"->statement(scanner,bankService);
                case "6"->ListAccount(scanner,bankService);
                case "7"->SearchAccount(scanner,bankService);
                case "0"->running=false;
            }

        }

    }

    private static void openAccount(Scanner scanner ,BankService bankService) {
        System.out.println("Customer name");
        String name=scanner.nextLine().trim();
        System.out.println("Customer email");
        String email=scanner.nextLine().trim();
        System.out.println("Account type (Savings/Current)");
        String type=scanner.nextLine().trim();
        System.out.println("Initial deposit (optional ,blank for 0)");
        String amoutstr=scanner.nextLine().trim();
        Double initial=Double.valueOf(amoutstr);
        String accountnumber =bankService.openAccount(name,email,type);
        if(initial>0)
            bankService.deposit(accountnumber,initial,"Initial Depsoit");
        System.out.println("Account Opened"+accountnumber);
    }

    private static void depsoit(Scanner scanner,BankService bankService) {
        System.out.println("Account Number");
        String accountNumber=scanner.nextLine().trim();
        System.out.println("Amount:");
        Double amount=Double.valueOf(scanner.nextLine().trim());
        bankService.deposit(accountNumber,amount,"Deposit");
        System.out.println("Deposited");
        
    }

    private static void withdraw(Scanner scanner,BankService bankService) {
        System.out.println("Account Number");
        String accountNumber=scanner.nextLine().trim();
        System.out.println("Amount:");
        Double amount=Double.valueOf(scanner.nextLine().trim());
        bankService.withdraw(accountNumber,amount,"withdraw");
        System.out.println("Withdraw");

    }

    private static void transfer(Scanner scanner,BankService bankService) {
        System.out.println("From Account :");
        String From=scanner.nextLine().trim();
        System.out.println(" To Account:");
        String to=scanner.nextLine().trim();
        System.out.println("Amount:");
        Double amount=Double.valueOf(scanner.nextLine().trim());
        bankService.transfer(From,to,amount,"Transfer");
        System.out.println("Transfered");
        
    }

    private static void statement(Scanner scanner,BankService bankService) {
        System.out.println("Account Number");
        String account=scanner.nextLine().trim();
        bankService.getStatement(account).forEach(t-> {
            System.out.println(t.getTimestamp()+"|"+t.getType()+"|"+t.getAmount()+"|"+t.getNote());
        });
        
    }

    private static void ListAccount(Scanner scanner,BankService bankService) {
        bankService.listAccount().forEach(a->{
            System.out.println(a.getAccountNumber()+"|"+a.getAccountType()+"|"+a.getBalance());
        });
    }

    private static void SearchAccount(Scanner scanner,BankService bankService) {
        System.out.println("Customer name contains");
        String q=scanner.nextLine().trim();
        bankService.searchAccountByCustomerName(q).forEach(account ->
                System.out.println(account.getAccountNumber()+"|"+account.getAccountType()+"|"+account.getBalance()));

        
    }
}
