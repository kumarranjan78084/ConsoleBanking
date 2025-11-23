package app;

import domain.TransectionType;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankService bankService = new BankServiceImpl();

        System.out.println("Welcome to Console Bank");

        boolean running = true;

        while(running){
            System.out.println(""" 
                    Choose given options by press corresponding number!
                    1) Create Account
                    2) Deposit
                    3) Withdraw
                    4) Transfer
                    5) Account Statement
                    6) List of All Account
                    7) Search Account (By Name)
                    8) Check Balance
                    0) Exit
                """);

            System.out.print("CHOOSE: ");

            String options = sc.nextLine().trim();
            switch (options){
                case "1":
                    openAccount(sc, bankService);
                    break;

                case "2":
                    depositAmount(sc, bankService);
                    break;

                case "3":
                    withdrawAmount(sc, bankService);
                    break;

                case "4":
                    transferMoney(sc, bankService);
                    break;

                case "5":
                    getStatements(sc, bankService);
                    break;

                case "6":
                    getAllAccount(sc, bankService);
                    break;

                case "7":
                    searchByName(sc, bankService);
                    break;

                case "8":
                    checkBalance(sc, bankService);
                    break;

                case "0":
                    running = false;
            }
        }
    }

    private static void getAllAccount(Scanner sc, BankService bankService) {

        System.out.println("--- ALL LIST OF ACCOUNT ---");
        bankService.getAllAccount();
    }

    private static void searchByName(Scanner sc, BankService bankService) {
        System.out.println("Enter Name: ");
        String keyword = sc.nextLine().trim();

        bankService.searchAccount(keyword);
    }

    private static void getStatements(Scanner sc, BankService bankService) {
        System.out.println("Enter Account Number: ");
        String accountNumber = sc.nextLine().trim();

        bankService.getStatement(accountNumber);
    }

    private static void transferMoney(Scanner sc, BankService bankService) {
        System.out.println("Enter Account from: ");
        String from = sc.nextLine().trim();
        System.out.println("Enter Account to: ");
        String to = sc.nextLine().trim();
        System.out.println("Enter Amount: ");
        String amountStr = sc.nextLine().trim();
        Double amount = Double.valueOf(amountStr);

        bankService.transferAmount(from, to, amount);

    }

    private static void checkBalance(Scanner sc, BankService bankService) {
        System.out.println("Enter Account Number: ");
        String accountNumber = sc.nextLine().trim();
        Double balance = bankService.checkBalance(accountNumber);
        System.out.println(accountNumber +" Current balance : " + balance);
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.println("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.println("Enter Email: ");
        String email = sc.nextLine().trim();
        System.out.println("Enter Address: ");
        String address = sc.nextLine().trim();
        System.out.println("Account Type (SAVING/CURRENT): ");
        String type = sc.nextLine().trim();
        System.out.println("Initial Deposit (optional, blank for 0): ");
        String amountStr = sc.nextLine().trim();
        Double amount = Double.valueOf(amountStr);

        bankService.openAccount(name, email, address, type, amount);
    }

    private static void depositAmount(Scanner sc, BankService bankService){
        System.out.println("Enter Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Enter Amount: ");
        String amountStr = sc.nextLine().trim();
        Double amount = Double.valueOf(amountStr);

        System.out.println(bankService.depositAmount(accountNumber, amount, TransectionType.DEPOSIT));

    }

    private static void withdrawAmount(Scanner sc, BankService bankService) {
        System.out.println("Enter Account Number: ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Enter Amount: ");
        String amountStr = sc.nextLine().trim();
        Double amount = Double.valueOf(amountStr);

        System.out.println(bankService.withdrawAmount(accountNumber, amount, TransectionType.WITHDRAW));
    }

}