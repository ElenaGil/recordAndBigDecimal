package org.example;

import java.math.BigDecimal;
import java.util.*;

public class BankService {
    public Set<Account> accounts = new HashSet<Account>();

    public String openAccount(Client client) {
        String newAccountNum = UUID.randomUUID().toString();
        Account account = new Account(newAccountNum, client.clientID());
        accounts.add(account);
        System.out.println("New Account has been created. AccountNumber: " + newAccountNum);
        return newAccountNum;
    }

    public void transferMoney(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        Account fromAccount = accounts.stream()
                .filter(account -> account.getAccountNumber().equals(fromAccountNumber)).findFirst().get();
        Account toAccount = accounts.stream()
                .filter(account -> account.getAccountNumber().equals(toAccountNumber)).findFirst().get();

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));
    }
}
