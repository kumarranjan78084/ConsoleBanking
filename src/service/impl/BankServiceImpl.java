package service.impl;

import domain.*;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientBalanceException;
import exceptions.InvalidException;
import exceptions.ValidationException;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransectionRepository;
import service.BankService;
import util.Validation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

public class BankServiceImpl implements BankService {

    private final AccountRepository accountRepository = new AccountRepository();
    private final TransectionRepository transectionRepository = new TransectionRepository();
    private  final CustomerRepository customerRepository = new CustomerRepository();

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final Validation<String> validateName = name -> {
        if (name == null || name.isBlank()) throw new ValidationException("Name is required");
    };

    private final Validation<String> validateEmail = email -> {
        if (email == null || !email.contains("@")) throw new ValidationException("Email is required");
    };

    private final Validation<String> validateType = type -> {
        if (type == null || !(type.equalsIgnoreCase(String.valueOf(AccountType.CURRENT)) ||
                type.equalsIgnoreCase(String.valueOf(AccountType.SAVINGS))))
            throw new ValidationException("Type must be SAVINGS or CURRENT");
    };

    private final Validation<Double> validateAmountPositive = amount -> {
        if (amount == null || amount < 0)
            throw new ValidationException("Please enter valid amount");
    };


    @Override
    public void openAccount(String name, String email, String address, String type, Double amount) {

        validateName.validate(name);
        validateEmail.validate(email);
        validateType.validate(type);

//      AC000001 - AC999999
        int size = accountRepository.findAll().size() + 1 ;
        String accountNumber = String.format("AC%06d", size);

        String customerId = UUID.randomUUID().toString();

        Account account = new Account(accountNumber, customerId, 0.0, type, LocalDateTime.now());
        Customer customer = new Customer(customerId, name, email, address);

        accountRepository.saveAccount(account);
        customerRepository.addCustomer(customer);
        depositAmount(accountNumber, amount, TransectionType.DEPOSIT);
        System.out.println("Account opened: "+ accountNumber);
    }

    @Override
    public String depositAmount(String accountNumber, Double amount, TransectionType type) {

        validateAmountPositive.validate(amount);

        String id = UUID.randomUUID().toString();
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not Found"));

        account.setBalance(account.getBalance() + amount);
        String customerId = account.getCustomerId();
        LocalDateTime timeStamp = LocalDateTime.now();

        Transection transection = new Transection(id, customerId, type, amount, timeStamp);
        transectionRepository.addTransection(transection);
        return "Deposit Done!";
    }

    @Override
    public String withdrawAmount(String accountNumber, Double amount, TransectionType type) {

        validateAmountPositive.validate(amount);

        String id = UUID.randomUUID().toString();
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not Found"));

        Double currentBalance = account.getBalance();

        if (amount == null || amount <= 0) {
            throw new InvalidException("Invalid amount");
        }

        if (currentBalance < amount) {
            throw new InsufficientBalanceException("Balance is not sufficient");
        }

        account.setBalance(currentBalance - amount);

        String customerId = account.getCustomerId();
        LocalDateTime timeStamp = LocalDateTime.now();

        Transection transection = new Transection(id, customerId, type, amount, timeStamp);
        transectionRepository.addTransection(transection);
        return "Withdraw Done!";
    }

    @Override
    public Double checkBalance(String accountNumber) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not Found"));
        return account.getBalance();
    }

    @Override
    public void transferAmount(String from, String to, Double amount) {

        validateAmountPositive.validate(amount);

        if(from.equals(to)){
            throw new InvalidException("Money cannot Transfer to Same Account");
        }

        String msg_withdraw = withdrawAmount(from, amount, TransectionType.TRANSFER_OUT);
        String msg_deposit = depositAmount(to, amount, TransectionType.TRANSFER_IN);


        System.out.println("Money Successfully Transferred");
    }

    @Override
    public void getStatement(String accountNumber) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not Found"));

        String customerId = account.getCustomerId();

        List<Transection> transectionList = transectionRepository.getTransactions(customerId);

        System.out.println("\n--- STATEMENT FOR ACCOUNT: " + accountNumber + " ---");
        for(Transection t : transectionList){
            System.out.println("Transection id: " +
                    t.getId() + " | " +
                    "Amount: "+
                    t.getAmount() + " | " +
                    t.getType() +" | " +
                    t.getTimeStamp().format(formatter));
        }
    }

    @Override
    public void searchAccount(String keyword) {

        List<Customer> customers = customerRepository.getCustomer(keyword);

        if (customers.isEmpty()) {
            System.out.println("No customer found with name: " + keyword);
            return;
        }
        for (Customer customer : customers) {

            Account account = accountRepository.findByCustomerId(customer.getCustomerId());

            if (account == null) {
                System.out.println("  No accounts found.");
            } else {
                System.out.println("Name: " + customer.getName() +
                        " | " + account.getAccountNumber() +
                        " | Type: " + account.getAccountType() +
                        " | " + account.getTimeStamp().format(formatter));
            }
        }
    }

    @Override
    public void getAllAccount() {
        List<Account> account = accountRepository.findAll();

        for(Account a: account){
            Customer customer = customerRepository.findCustomer(a.getCustomerId());
            System.out.println(a.getAccountNumber() +
                    " | Name: " + customer.getName() +
                    " | Type: " + a.getAccountType() + " | " +
                    a.getTimeStamp().format(formatter));
        }
    }
}
