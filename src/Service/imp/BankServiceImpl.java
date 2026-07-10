package Service.imp;

import Repository.AccountRepository;
import Repository.CustomerRepository;
import Repository.TransactionRepository;
import Service.BankService;
import com.sun.jdi.PrimitiveValue;
import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import Exception.AccountNotFoundException;
import Exception.ValidationException;
import Exception.FundInsufficientException;
import util.Validation;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import static domain.Type.TRANSFER_OUT;

public class BankServiceImpl implements BankService {

private  final AccountRepository accountRepository=new AccountRepository();
private final TransactionRepository transactionRepository=new TransactionRepository();
private final CustomerRepository customerRepository=new CustomerRepository();

// VALIDATIONS
private final Validation<String> validateName=name->{
    if(name==null||name.isBlank()) throw new ValidationException("Name is Required");
};

private final Validation<String> validateEmail=email->{
    if(email==null||email.isBlank()) throw new ValidationException("Email is Required");
    if(!email.contains("@gmail.com")) throw new ValidationException("Email address is invalid");
};

private final Validation<String> validateAccType=AccType->{
    if(AccType==null||AccType.isBlank()|| !(AccType.equalsIgnoreCase("SAVING") || AccType.equalsIgnoreCase("CURRENT"))) throw new ValidationException(" Acc Type must be SAVING or CURRENT");

};

private final Validation<Double> validateBalance= balance->{
    if(balance==null||balance<0) throw new ValidationException("valid Amount is Required");
};





    @Override
    public String openAccount(String name, String Email, String accountType, Double balance) {
        validateName.validate(name);
        validateEmail.validate(Email);
        validateAccType.validate(accountType);
        validateBalance.validate(balance);

       String customerId = UUID.randomUUID().toString();

       //create customer
       Customer c = new Customer(Email, customerId , name);
       CustomerRepository.save(c);

       //CHANGE LATER --->10
    //   String accountNumber = UUID.randomUUID().toString();

        String accountNumber = getAccountNumber();
        Account account= new Account(accountNumber , accountType , balance , customerId , Email , name  );

        // SAVE
        accountRepository.save(account);
        return account.getAccountNumber();


    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findALL().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .toList();
    }

    @Override
    public void deposit(String accountNumber, double balance, String note) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account number not found: " + accountNumber));

        //validation
       validateBalance.validate(balance);
        account.setBalance(account.getBalance()+balance);
        Transaction transaction = new Transaction(account.getAccountNumber(), balance, UUID.randomUUID().toString() , "deposite" , LocalDateTime.now() , Type.DEPOSITE );
        transactionRepository.add( transaction);
    }

    @Override
    public boolean withdraw(String accountNumber, double balance, String note) {

        validateBalance.validate(balance);
        Account account=accountRepository.findByNumber(accountNumber).orElseThrow(()-> new AccountNotFoundException("Account number not found :"+accountNumber));
        if(account.getBalance()>balance){
            account.setBalance(account.getBalance()-balance);
            Transaction transaction=new Transaction(account.getAccountNumber() , balance ,  UUID.randomUUID().toString() , "withdraw", LocalDateTime.now() , Type.WITHDRAW );
            transactionRepository.add( transaction);
            return true;
        }
        else{
            System.out.println("Insufficient balance");
            return false;
        }

    }

    @Override
    public boolean transfer(String from, String to, double balance, String transfer) {
        if(from.equals(to)){
            throw new ValidationException("tansaction could not be initiated within the same account");
        }


        Account fromtransfer= accountRepository.findByNumber(from)
                .orElseThrow(()-> new AccountNotFoundException("Account number not found :"+from));

        Account totransfer= accountRepository.findByNumber(to)
                .orElseThrow(()-> new RuntimeException("Account number not found :"+to));

        validateBalance.validate(balance);
        if(fromtransfer.getBalance()>balance){
            fromtransfer.setBalance(fromtransfer.getBalance()-balance);
            Transaction transaction=new Transaction(fromtransfer.getAccountNumber()  ,balance,UUID.randomUUID().toString() , " transfer to :"+totransfer.getAccountNumber() , LocalDateTime.now() , Type.TRANSFER_OUT );
            transactionRepository.add( transaction);
            totransfer.setBalance(totransfer.getBalance()+balance);
            Transaction transaction1=new Transaction(totransfer.getAccountNumber() , balance , UUID.randomUUID().toString() , "receive from :"+fromtransfer.getAccountNumber(), LocalDateTime.now() , Type.TRANSFER_IN );
            transactionRepository.add( transaction1);
            return true;
        }

        else{
            System.out.println("Insufficient balance in your account : "+fromtransfer.getAccountNumber()+"to transfer");
            return false;
        }



    }

    @Override
    public List<Transaction> getstatements(String accountNumber) {
       return transactionRepository.findByAccount(accountNumber)
               .stream().sorted(Comparator.comparing(Transaction::getTimeStamp))
               .toList();
    }

    @Override
    public List<Account> searchByName(String name) {
        validateName.validate(name);
        String query=(name==null)? "": name.toLowerCase();
        List<Account> result=new ArrayList<>();
        for(Customer c:customerRepository.findAll())
        {
            if(c.getName().toLowerCase().contains(query))
            {
                result.addAll(accountRepository.findByCustomerName(c.getName()));
            }
        }


        return result;


    }

    private String getAccountNumber() {
        int size = accountRepository.findALL().size()+1;
        return String.format("AC%06d",size);
    }
}
