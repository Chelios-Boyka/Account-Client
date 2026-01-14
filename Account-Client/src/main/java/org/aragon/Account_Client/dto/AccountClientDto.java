package org.aragon.Account_Client.dto;

public record AccountClientDto(
        Long id,
        String accountName,
        Double balance,
        String password
) {
}
