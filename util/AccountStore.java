package util;

import model.Account;
import java.util.ArrayList;
import java.util.List;

public class AccountStore {

    private static final List<Account> accounts = new ArrayList<>();

    static {
        accounts.add(new Account(1234, 10000));
        accounts.add(new Account(4321, 5000));
        accounts.add(new Account(1111, 20000));
    }

    public static Account findAccountByPin(int pin) {
        for (Account account : accounts) {
            if (account.authenticate(pin)) {
                return account;
            }
        }
        return null;
    }
}
