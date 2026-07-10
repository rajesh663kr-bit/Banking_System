package Repository;

import domain.Account;
import domain.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepository {
    private static final Map<String, Customer> customerById = new HashMap<>();

    public static void save(Customer c) {
        customerById.put(c.getId(), c);
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customerById.values());
    }
}
