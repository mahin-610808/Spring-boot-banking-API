package com.mahin.bank.service;

import com.mahin.bank.exception.AccountNotFoundException;
import com.mahin.bank.model.Account;
import com.mahin.bank.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    private final AccountRepository repo;

    public AccountService(AccountRepository repo){
        this.repo=repo;
    }
    public Account createAccount(Account account){
        return repo.save(account);
    }

    public Account getById(long id){
        return repo.findById(id).orElseThrow(
                ()->new AccountNotFoundException("Account not found"+ id)
                );
    }
    public Account deposit(long id,double amount){
        Account acc=repo.getById(id);
        acc.setBalance(acc.getBalance()+amount);
        return repo.save(acc);
    }

    public Account withdraw(long id,double amount){
        Account acc= repo.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + id));


        if(acc.getBalance()<amount) {throw new RuntimeException("Insufficient Balance!");
        }
        acc.setBalance(acc.getBalance()-amount);
        return repo.save(acc);
    }

    public String transfer(long fromId, long toId,double amount){
        Account from=withdraw(fromId,amount);
        Account to=deposit(toId,amount);
        return "Transfer Successful!";
    }

}
