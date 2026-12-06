package com.javafundamentals;

import java.util.Scanner;

public class BankDetails {

    static Scanner sc = new Scanner(System.in);

    String bankName;
    String accountHolder;
    String accountNumber;
    String accountType;
    double balance;

    public static void main(String[] args) {

        BankDetails b = new BankDetails();

        System.out.print("Enter Bank Name: ");
        b.bankName = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        b.accountHolder = sc.nextLine();

        System.out.print("Enter Account Number: ");
        b.accountNumber = sc.nextLine();

        System.out.print("Enter Account Type: ");
        b.accountType = sc.nextLine();

        System.out.print("Enter Balance: ");
        b.balance = sc.nextDouble();

        System.out.println("------- Bank Details -------");

        System.out.println("Bank Name: " + b.getBankName());
        System.out.println("Account Holder: " + b.getAccountHolder());
        System.out.println("Account Number: " + b.getAccountNumber());
        System.out.println("Account Type: " + b.getAccountType());
        System.out.println("Balance: " + b.getBalance());
    }

    String getBankName() {
        return bankName;
    }

    String getAccountHolder() {
        return accountHolder;
    }

    String getAccountNumber() {
        return accountNumber;
    }

    String getAccountType() {
        return accountType;
    }

    double getBalance() {
        return balance;
    }
}