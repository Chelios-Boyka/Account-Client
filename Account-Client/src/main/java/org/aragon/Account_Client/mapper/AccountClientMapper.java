package org.aragon.Account_Client.mapper;

import org.aragon.Account_Client.dto.AccountClientDto;
import org.aragon.Account_Client.entity.AccountClientEntity;

public class AccountClientMapper {

    public static AccountClientEntity mapToAccountClientEntity(AccountClientDto accountClientDto) {

        AccountClientEntity accountClientEntity = new AccountClientEntity(
                accountClientDto.id(),
                accountClientDto.accountName(),
                accountClientDto.balance(),
                accountClientDto.password()
        );
        return accountClientEntity;
    }

    public static AccountClientDto mapToAccountClientDto(AccountClientEntity accountClientEntity) {
        AccountClientDto accountClientDto = new AccountClientDto(
                accountClientEntity.getId(),
                accountClientEntity.getAccountName(),
                accountClientEntity.getBalance(),
                accountClientEntity.getPassword()
                );
        return accountClientDto;
    }
}
