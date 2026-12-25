package org.example.bankSystem.model;


import lombok.Getter;
import lombok.Setter;

    @Getter
    @Setter

    public class GharzolhasaneAccount extends Account {

        public GharzolhasaneAccount(
                double balance,
                String cardNumber,
                String password,
                User owner,
                double governmentShare
        ) {
            super(balance, cardNumber, password, owner, governmentShare);
        }

        @Override
        protected double getDailyWithdrawalLimit() {
            return 0.0;
        }


            @Override
            protected double calculateInterest() {
                return 0.0;
            }



        @Override
        public boolean canReceiveDeposit() {
            return false;
        }



        @Override
        public boolean deposit(double amount) {
            return false;
        }

        @Override
        public boolean withdraw(double amount) {
            return false;
        }

    }


