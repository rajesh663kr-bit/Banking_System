package Repository;

import domain.Account;
import domain.Transaction;

import java.util.*;

public class TransactionRepository {
    private final Map<String, List<Transaction>> TxByaccounts = new HashMap<>();
    public void add( Transaction transaction) {
       List<Transaction> transactionsList= TxByaccounts.computeIfAbsent(transaction.getAccountNumber(),
                k->new ArrayList<>());
       transactionsList.add(transaction);
    }

    public List<Transaction> findByAccount(String accountNumber) {
        return new ArrayList<>(TxByaccounts.getOrDefault(accountNumber, Collections.emptyList()));
    }
}
