package org.example.bankSystem.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

    @Getter
    @Setter
    @NoArgsConstructor
    public class GharzolhasaneAccount extends Account {

        public GharzolhasaneAccount(double balance, String cardNumber, String password, User owner) {
            super(balance, cardNumber, password, owner);
        }
    }

