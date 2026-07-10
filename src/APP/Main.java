package APP;

import Service.BankService;
import Service.imp.BankServiceImpl;
import domain.Account;
import Exception.ValidationException;

import javax.sound.midi.Receiver;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BankService bankService=new BankServiceImpl() ;

        boolean running = true;
        System.out.println("Welcome to Console Bank");

        while(running) {
            System.out.println("""
                    
                    --- MAIN MENU ---
                    1) OPEN ACCOUNTS
                    2) DEPOSIT
                    3) WITHDRAW
                    4) TRANSFER
                    5) ACCOUNT STATEMENTS
                    6) LIST ACCOUNTS
                    7) SEARCH ACCOUNTS BY CUSTOMER NAME
                    0) EXIT
                    """);
            System.out.print("Enter your choice: ");
            String choice = input.nextLine().trim();
            System.out.println("Your choice: " + choice);



            // Modern switch statement (no breaks needed)
            switch(choice) {
                case "0" -> {
                    running = false;
                    System.out.println("Thank you for using Console Bank. Goodbye!");
                }
                case "1" -> openAccount(input , bankService);
                case "2" -> deposit(input , bankService);
                case "3" -> withdraw(input , bankService);
                case "4" -> transfer(input , bankService);
                case "5" -> accountStatement(input , bankService);
                case "6" -> listOfAccounts(input , bankService);
                case "7" -> searchAccount(input , bankService);
                default -> System.out.println("Invalid choice. Please select a valid option.");
            }
            if(!choice.equals("0")) {
                System.out.println("Do you want to continue? Y/N");
                String answer = input.nextLine().trim();
                if(answer.equalsIgnoreCase("N")) {
                    running = false;
                    System.out.println("Thank you for using Console Bank. Goodbye!");
                }


            }

        }

        input.close(); // Good practice to close the scanner when done
    }

    private static void openAccount(Scanner input , BankService bankService) {
        System.out.println("Customer Name : ");
        String name= input.nextLine().trim();
        System.out.println("Customer Email : ");
        String email=input.nextLine().trim();
        System.out.println("Account Type(SAVING /CURRENT) : ");
        String accountType= input.nextLine().trim();
        System.out.println("Initial Deposite Amount(Optional) , bank for 0 : ");

        double balance= Double.parseDouble(input.nextLine().trim());
        if(balance<0){
            throw new ValidationException("Enter valid Amount");
        }
        String accountNumber =  bankService.openAccount(name,email,accountType, (double) 0);
        if(balance>0)
        {
            bankService.deposit(accountNumber , balance , " initial Deposit");
        }
        System.out.println("Account is created successfully with account number : "+accountNumber);


    }

    private static void deposit(Scanner input , BankService bankService) {
        System.out.println("Account Number : ");
        String accountNumber= input.nextLine().trim();
        System.out.println("Amount : ");
        double balance= Double.parseDouble(input.nextLine().trim());
        bankService.deposit(accountNumber , balance , "Deposit");
        System.out.println("Amount to be deposited  ");

    }

    private static void withdraw(Scanner input , BankService bankService) {
        System.out.println("Account Number : ");
        String accountNumber= input.nextLine().trim();
        System.out.println("Amount : ");
        double balance= Double.parseDouble(input.nextLine().trim());

      boolean check=  bankService.withdraw(accountNumber , balance , "Withdraw");
       if(check) System.out.println("Amount to be withdrawn  ");
    }

    private static void transfer(Scanner input , BankService bankService) {
        System.out.println("Sender Account Number : ");
        String from= input.nextLine().trim();
        System.out.println("Amount : ");
        double balance= Double.parseDouble(input.nextLine().trim());
        System.out.println("Receiver Account Number : ");
        String to= input.nextLine().trim();
       boolean check= bankService.transfer(from , to , balance , "transfer");
       if(check) System.out.println("amount is Transfered successfully");

    }

    private static void accountStatement(Scanner input , BankService bankService) {

        System.out.println("Account Number : ");
        String accountNumber= input.nextLine().trim();
        System.out.println("Account Type : ");
        String accountType= input.nextLine().trim();
        bankService.getstatements(accountNumber).forEach(t->{
            System.out.println(t.getTimeStamp()+" | "+t.getBalance()+" | "+t.getNotes()+" | "+t.getType());
        });
    }

    private static void listOfAccounts(Scanner input , BankService bankService) {
        bankService.listAccounts().stream().forEach(a->{
            System.out.println(a.getAccountNumber()+" | "+a.getName()+" | " +a.getAccountType()+" | "+ a.getCustomerId()+" | "+a.getBalance());

        });
    }

    private static void searchAccount(Scanner input  , BankService bankService) {
        System.out.println("Enter Name : ");
        String name= input.nextLine().trim();
       List<Account>searchlist= bankService.searchByName(name);
       searchlist.forEach(a->{
           System.out.println(a.getName()+" | "+a.getAccountNumber()+" | "+a.getEmail()+" | "+a.getAccountType()+" | "+a.getBalance());
       });
    }
}