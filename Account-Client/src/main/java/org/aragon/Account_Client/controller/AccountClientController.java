package org.aragon.Account_Client.controller;

import org.aragon.Account_Client.dto.AccountClientDto;
import org.aragon.Account_Client.service.AccountClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/account-clients")
public class AccountClientController {

    private AccountClientService accountClientService;

    public AccountClientController(AccountClientService accountClientService) {
        this.accountClientService = accountClientService;
    }

    /// Add account client REST API
    @PostMapping
    public ResponseEntity<AccountClientDto> addAccount(@RequestBody AccountClientDto accountClientDto) {
        return ResponseEntity.ok(accountClientService.addAccount(accountClientDto));
    }
}
