package com.wipro.ftrs.service;

import java.time.LocalDate;
import java.util.ArrayList;
import com.wipro.ftrs.entity.Account;
import com.wipro.ftrs.entity.TransactionRecord;
import com.wipro.ftrs.util.AccountNotFoundException;
import com.wipro.ftrs.util.InsufficientBalanceException;
import com.wipro.ftrs.util.InvalidTransactionException;

public class FinancialTransactionService {

    private ArrayList<Account> accounts;
    private ArrayList<TransactionRecord> transactions;
    public FinancialTransactionService(ArrayList<Account> accounts,ArrayList<TransactionRecord> transactions) {
        this.accounts = accounts;
        this.transactions = transactions;
    }
    public void addAccount(Account acc) {
        for (Account a : accounts) {
            if (a.getAccountId().equals(acc.getAccountId())) {
                System.out.println("Account already exists.");
                return;
            }
        }
        accounts.add(acc);
    }
    public Account findAccount(String accountId)throws AccountNotFoundException {
        for (Account a : accounts) {
            if (a.getAccountId().equals(accountId)) {
                return a;
            }
        }
        throw new AccountNotFoundException();
    }
    public void deposit(String accountId,double amount,String remarks)throws AccountNotFoundException,InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException();
        }
        Account acc = findAccount(accountId);
        acc.setBalance(acc.getBalance() + amount);
        TransactionRecord tr = new TransactionRecord();
        tr.setTransactionId("T" + (transactions.size() + 1));
        tr.setAccountId(accountId);
        tr.setType("Deposit");
        tr.setAmount(amount);
        tr.setDate(LocalDate.now().toString());
        tr.setRemarks(remarks);
        transactions.add(tr);
    }
    public void withdraw(String accountId, double amount,String remarks) throws AccountNotFoundException, InvalidTransactionException,InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidTransactionException();
        }
        Account acc = findAccount(accountId);
        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException();
        }
        acc.setBalance(acc.getBalance() - amount);
        TransactionRecord tr = new TransactionRecord();
        tr.setTransactionId("T" + (transactions.size() + 1));
        tr.setAccountId(accountId);
        tr.setType("Withdraw");
        tr.setAmount(amount);
        tr.setDate(LocalDate.now().toString());
        tr.setRemarks(remarks);
        transactions.add(tr);
    }
    public void transfer(String fromAccountId,String toAccountId,double amount,String remarks)throws AccountNotFoundException,InvalidTransactionException,InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidTransactionException();
        }
        Account sender = findAccount(fromAccountId);
        Account receiver = findAccount(toAccountId);
        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException();
        }
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
        TransactionRecord tr1 = new TransactionRecord();
        tr1.setTransactionId("T" + (transactions.size() + 1));
        tr1.setAccountId(fromAccountId);
        tr1.setType("Transfer Out");
        tr1.setAmount(amount);
        tr1.setDate(LocalDate.now().toString());
        tr1.setRemarks(remarks);
        transactions.add(tr1);
        TransactionRecord tr2 = new TransactionRecord();
        tr2.setTransactionId("T" + (transactions.size() + 1));
        tr2.setAccountId(toAccountId);
        tr2.setType("Transfer In");
        tr2.setAmount(amount);
        tr2.setDate(LocalDate.now().toString());
        tr2.setRemarks(remarks);
        transactions.add(tr2);
    }
    public ArrayList<TransactionRecord> getTransactionHistory(String accountId)throws AccountNotFoundException {
        findAccount(accountId);
        ArrayList<TransactionRecord> history = new ArrayList<>();
        for (TransactionRecord tr : transactions) {
            if (tr.getAccountId().equals(accountId)) {
                history.add(tr);
            }
        }
        return history;
    }
    public double calculateBalance(String accountId)throws AccountNotFoundException {
        Account acc = findAccount(accountId);
        return acc.getBalance();
    }
    public String generateAccountSummary(String accountId)throws AccountNotFoundException {
        Account acc = findAccount(accountId);
        ArrayList<TransactionRecord> history =getTransactionHistory(accountId);
        String summary = "";
        summary += "Account ID : " + acc.getAccountId() + "\n";
        summary += "Account Holder : " + acc.getAccountHolderName() + "\n";
        summary += "Current Balance : " + acc.getBalance() + "\n";
        summary += "Total Transactions : " + history.size() + "\n";
        if (!history.isEmpty()) {
            TransactionRecord last = history.get(history.size() - 1);
            summary += "Last Transaction : "+ last.getType()+ " "+ last.getAmount()+ " on "+ last.getDate();
        }
        return summary;
    }
}