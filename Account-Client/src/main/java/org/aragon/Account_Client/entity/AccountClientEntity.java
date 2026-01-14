package org.aragon.Account_Client.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Account-Client")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountClientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_name", nullable = false, unique = true)
    private String accountName;

    @Column(name = "balance")
    private double balance;

    @Transient
    private String password;
}
