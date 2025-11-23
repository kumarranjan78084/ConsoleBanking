package repository;

import domain.Transection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransectionRepository {

    Map<String, List<Transection>> transectionsByCustomer = new HashMap<>();


    public void addTransection(Transection transection) {
        transectionsByCustomer
                .computeIfAbsent(transection.getCustomerId(), k -> new ArrayList<>())
                .add(transection);
    }


    public List<Transection> getTransactions(String customerId) {
        return transectionsByCustomer.getOrDefault(customerId, new ArrayList<>());
    }
}
