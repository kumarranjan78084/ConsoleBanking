package service;

import domain.TransectionType;


public interface BankService {

    public void openAccount(String name, String email, String address, String type, Double amount);

    public String depositAmount(String accountNumber, Double amount, TransectionType type);

    public String withdrawAmount(String accountNumber, Double amount, TransectionType type);

    public Double checkBalance(String accountNumber);

    public void transferAmount(String from, String to, Double amount);

    public void getStatement(String accountNumber);

    public void searchAccount(String keyword);

    public void getAllAccount();
}
