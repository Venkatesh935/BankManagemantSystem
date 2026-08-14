package com.venkatesh.banking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    @Autowired
    AccountRepository repo;

    @Autowired
    UserRepository userRepository;

    // ================= LOGIN =================

    public boolean login(String username, String password){

        User user = userRepository.findByUsername(username);

        if(user != null && user.getPassword().equals(password)){
            return true;
        }

        return false;
    }

    // ================= REGISTER =================

    public void register(User user){

        userRepository.save(user);
    }

    // ================= CREATE ACCOUNT =================

    public void createAccount(Account acc){

        // Generate automatic 12 digit account number
        String accNo = String.valueOf(
                (long)(Math.random() * 900000000000L) + 100000000000L
        );

        acc.setAccountNumber(accNo);

        // default account status
        acc.setStatus("ACTIVE");

        repo.save(acc);
    }

    // ================= DEPOSIT =================

    public String deposit(String accountNumber, int pin, double amount){

        Account acc = repo.findByAccountNumber(accountNumber);

        if(acc == null){
            return "Invalid Account Number";
        }

        if(acc.getPin() != pin){
            return "Wrong PIN";
        }

        acc.setBalance(acc.getBalance() + amount);

        repo.save(acc);

        return "Money Deposited Successfully";
    }

    // ================= WITHDRAW =================

    public String withdraw(String accountNumber, int pin, double amount){

        Account acc = repo.findByAccountNumber(accountNumber);

        if(acc == null){
            return "Invalid Account Number";
        }

        if(acc.getPin() != pin){
            return "Wrong PIN";
        }

        if(acc.getBalance() < amount){
            return "Insufficient Balance";
        }

        acc.setBalance(acc.getBalance() - amount);

        repo.save(acc);

        return "Money Withdrawn Successfully";
    }

    // ================= CHECK BALANCE =================

    public double getBalance(String accountNumber, int pin){

        Account acc = repo.findByAccountNumber(accountNumber);

        if(acc == null){
            return -1;
        }

        if(acc.getPin() != pin){
            return -2;
        }

        return acc.getBalance();
    }
    public Account getAccountDetails(String accountNumber){

        return repo.findByAccountNumber(accountNumber);
    }
}