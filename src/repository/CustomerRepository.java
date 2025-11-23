package repository;

import domain.Customer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CustomerRepository {

    private final Map<String, Customer> customerList = new HashMap<>();

    public void addCustomer(Customer customer){
        customerList.put(customer.getCustomerId(), customer);
    }

    public List<Customer> getCustomer(String keyword){
        String lowerCase = keyword.toLowerCase();

        return customerList.values().stream()
                .filter(c -> c.getName().toLowerCase().contains(lowerCase))
                .collect(Collectors.toList());
    }

    public Customer findCustomer(String customerId){
        return customerList.values().stream()
                .filter(c -> c.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }
}
