package com.mahin.bank.controller;

import com.mahin.bank.model.Account;
import com.mahin.bank.service.AccountService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/account")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service){
        this.service=service;
    }
    @PostMapping
    public Account create(@RequestBody Account account){
        return service.createAccount(account);
    }
    @GetMapping("/{id}")
    public Account getById(@PathVariable long id){
        return service.getById(id);
    }

    @PutMapping("/{id}/deposit/{amount}")
    public Account deposit(@PathVariable long id, @PathVariable double amount){
        return service.deposit(id,amount);
    }

    @PutMapping("/{id}/withdraw/{amount}")
    public Account withdraw(@PathVariable long id, @PathVariable double amount){
        return service.withdraw(id,amount);
    }
    @PutMapping("/transfer/{fromId}/{toId}/{amount}")
    public String transfer(@PathVariable long fromId,
                           @PathVariable long toId,
                           @PathVariable double amount){
        return service.transfer(fromId,toId,amount);
    }

}
