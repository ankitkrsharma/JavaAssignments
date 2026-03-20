package model;

import exceptions.InsufficientBalanceException;
import exceptions.InvalidAmountException;

public class SavingAccount extends Account{

	private long minBalance;
	public SavingAccount(long accountNumber,String accountName,long accountBalance, long minBalance) throws InvalidAmountException{
		// TODO Auto-generated constructor stub
	
		super(accountNumber,accountName,accountBalance);
		this.setMinBalance(minBalance);
	
	}
	public long getMinBalance() {
		return minBalance;
	}
	public void setMinBalance(long minBalance) {
		this.minBalance = minBalance;
	}
	@Override
	public void deposit(long amount) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void withdraw(long amount) throws InvalidAmountException {
		// TODO Auto-generated method stub
		//implement exceptions
		if(amount<0) {
			throw new InvalidAmountException("Invalid Amount");
			
		}
		if(amount>this.getAccountBalance()-this.minBalance) {
			throw new InsufficientBalanceException("Insufficient Balance");
		}
		this.setAccountBalance(this.getAccountBalance()-amount);
		
	}

}
