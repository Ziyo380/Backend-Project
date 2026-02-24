package com.example.demo.web.rest;

import com.example.demo.entity.Account;
import com.example.demo.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/accounts")
public class AccountResource {

    private final AccountService accountService;

    public AccountResource(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping()
    public ResponseEntity save(@RequestBody Account account) {
        Account result = accountService.save(account);
        return ResponseEntity.ok(result);
    }

    @PutMapping
    public ResponseEntity update(@RequestBody Account account) {
        if (account.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        Account result = accountService.save(account);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getone(@PathVariable Long id) {
        Account result = accountService.findById(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping
    public ResponseEntity getAll() {
        List<Account> accounts = accountService.findAll();
        return ResponseEntity.ok(accounts);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        accountService.delete(id);
        return ResponseEntity.ok("Qator ochrildi");
    }
}
