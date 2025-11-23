package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {

    private final Map<String, Account> listAccount = new HashMap<>();

    public void saveAccount(Account account) {
        listAccount.put(account.getAccountNumber(), account);
    }

    public List<Account> findAll() {
        return new ArrayList<>(listAccount.values());
    }


    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(listAccount.get(accountNumber));
    }

    public Account findByCustomerId(String customerId){
        return listAccount.values().stream()
                .filter(a -> a.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }

}
