package org.example.BankingManagementSystem.controller;

    public class Transaction {

        private int transactionId;
        private String customer;
        private double amount;

        public Transaction(int transactionId, String customer, double amount) {
            this.transactionId = transactionId;
            this.customer = customer;
            this.amount = amount;
        }

        public int getTransactionId() { return transactionId;}
        public String getCustomer() { return customer;}
        public double getAmount() {return amount;}

        @Override
        public String toString() {
            return transactionId + " | " + customer + " | " + amount;
        }
    }


