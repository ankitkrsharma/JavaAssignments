package model;

import exceptions.InsufficientBalanceException;
import exceptions.InvalidAmountException;

public class CurrentAccount extends Account {

    public CurrentAccount(long accNo, String name, long balance)
            throws InvalidAmountException {
        super(accNo, name, balance);
    }

    @Override
    public void deposit(long amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }
        setAccountBalance(getAccountBalance() + amount);
    }

    @Override
    public void withdraw(long amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid amount");
        }
        if (amount > getAccountBalance()) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        setAccountBalance(getAccountBalance() - amount);
    }
}
