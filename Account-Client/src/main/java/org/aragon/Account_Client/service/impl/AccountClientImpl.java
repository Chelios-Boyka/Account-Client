package org.aragon.Account_Client.service.impl;

import org.aragon.Account_Client.dto.AccountClientDto;
import org.aragon.Account_Client.entity.AccountClientEntity;
import org.aragon.Account_Client.mapper.AccountClientMapper;
import org.aragon.Account_Client.repository.AccountClientRepository;
import org.aragon.Account_Client.service.AccountClientService;
import org.springframework.stereotype.Service;

@Service
public class AccountClientImpl implements AccountClientService {

    private AccountClientRepository accountClientRepository;

    public AccountClientImpl(AccountClientRepository accountClientRepository) {
        this.accountClientRepository = accountClientRepository;
    }

    @Override
    public AccountClientDto addAccount(AccountClientDto accountClientDto) {
        AccountClientEntity accountClientEntity = AccountClientMapper.mapToAccountClientEntity(accountClientDto);
        AccountClientEntity savedAccountClient = accountClientRepository.save(accountClientEntity);

        return AccountClientMapper.mapToAccountClientDto(savedAccountClient);
    }
}
