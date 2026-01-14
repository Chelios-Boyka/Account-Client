package org.aragon.Account_Client.repository;

import org.aragon.Account_Client.entity.AccountClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountClientRepository extends JpaRepository<AccountClientEntity, Long> {
}
