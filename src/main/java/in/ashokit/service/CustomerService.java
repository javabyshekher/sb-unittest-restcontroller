package in.ashokit.service;

import in.ashokit.dto.Customer;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomerService {

    private Map<Integer, Customer> customerMap = new HashMap<>();

    public boolean createCustomer(Customer customer) {
        if(!customerMap.containsKey(customer.getId())) {
            customerMap.put(customer.getId(), customer);
            return true;
        }
        return false;
    }

    public Customer fetchCustomer(int id) {
        return customerMap.get(id);
    }
}
