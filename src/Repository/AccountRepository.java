package Repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    private final Map<String, Account> accountsByNumber = new HashMap<>();
    public void save (Account account){
        accountsByNumber.put(account.getAccountNumber(), account);

    }

    public List<Account> findALL() {

        return new ArrayList<>(accountsByNumber.values());
    }

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountsByNumber.get(accountNumber));
    }

    public List<Account> findByCustomerName(String name) {
        List<Account> result = new ArrayList<>();
        for(Account account : accountsByNumber.values()){
            if(account.getName().equals(name)){
                result.add(account);
            }
        }
        return result;
    }
}
