package repository;

import domain.Transaction;

import java.util.*;

public class TransactionRepository {
    private final Map<String, List<Transaction>> txByAmount=new HashMap<>();

    public void add(Transaction transaction) {
        List<Transaction> list=txByAmount.computeIfAbsent(transaction.getAccountNumber(),
                k-> new ArrayList<>());

        list.add(transaction);
    }

    public List<Transaction> findByAccount(String account) {
        return new ArrayList<>(txByAmount.getOrDefault(account, Collections.emptyList()));

    }
}
