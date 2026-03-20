package model;

import exceptions.InvalidAmountException;

public abstract class Account {

	private long accountNumber = 0;
	private String accountName = null;
	private long accountBalance = 0;

	public Account(long accountNumber, String accountName, long accountBalance) throws InvalidAmountException {

		if (accountBalance < 0) {
			throw new InvalidAmountException("Initial balance cannot be negative");
		}

		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.accountBalance = accountBalance;
	}



	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public long getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(long accountBalance) {
		this.accountBalance = accountBalance;
	}

	abstract public void deposit(long amount) throws InvalidAmountException;

	abstract public void withdraw(long amount) throws InvalidAmountException;

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "  A_Number: " + this.getAccountNumber() + "  A_Name: " + this.getAccountName() + "   A_Balance:  "
				+ this.getAccountBalance();
	}

}
