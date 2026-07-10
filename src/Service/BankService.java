package Service;

import domain.Account;
import domain.Transaction;

import java.util.List;

public interface BankService {
   String openAccount(String name , String accountType , String Email , Double balance);
   List<Account> listAccounts();
  void deposit(String accountNumber, double balance, String note);
  boolean withdraw(String accountNumber, double balance, String note);

    boolean transfer(String from, String to, double balance, String transfer);

    List<Transaction> getstatements(String accountNumber);

    List<Account> searchByName(String name);
}
