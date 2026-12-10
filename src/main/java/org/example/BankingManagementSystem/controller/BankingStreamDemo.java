package org.example.BankingManagementSystem.controller;


import java.util.*;
import java.util.stream.Collectors;

    public class BankingStreamDemo {

        public static void main(String[] args) {

            // Adding banking transaction data

            List<Transaction> transactions = Arrays.asList(

                    new Transaction(108, "John", 5000),
                    new Transaction(102, "David", 2000),
                    new Transaction(103, "Smith", 8000),
                    new Transaction(104, "John", 3000),
                    new Transaction(105, "David", 1000)

            );

            // Display all transactions

            System.out.println("All Transactions:");

            transactions.forEach(System.out::println);

            // Find transactions greater than 3000

            System.out.println("\nTransactions greater than 3000:");

            transactions.stream()
                    .filter(t -> t.getAmount() > 3000)
                    .forEach(System.out::println);

            // Get customer names

            System.out.println("\nCustomer Names:");

            transactions.stream()
                    .map(Transaction::getCustomer)
                    .distinct()
                    .forEach(System.out::println);

            // Calculate total transaction amount

            double total = transactions.stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();

            System.out.println("\nTotal Amount: " + total);

            // Find highest transaction

            Optional<Transaction> highest = transactions.stream()
                    .max(Comparator.comparing(Transaction::getAmount));

            System.out.println("\nHighest Transaction:");

            highest.ifPresent(System.out::println);
        }
    }


