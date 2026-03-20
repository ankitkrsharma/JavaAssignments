package repositories;

import java.util.ArrayList;

import exceptions.InvalidAmountException;
import model.Account;
import model.CurrentAccount;
import model.SavingAccount;

public class AccountData {
	private static ArrayList<Account> accounts=new ArrayList<>();
	public static void addAccount(long accountNumber,String acountName,long accountBalance) throws InvalidAmountException {
		Account account=new CurrentAccount(accountNumber, acountName, accountBalance);
		accounts.add(account);
		
	}
	public static void addAccount(long accountNumber,String acountName,long accountBalance,long minBalance) throws InvalidAmountException {
		Account account=new SavingAccount(accountNumber, acountName, accountBalance,minBalance);
		accounts.add(account);
		
	}

	

	public static ArrayList<Account> getAccounts() {
		return accounts;
	}
	
	


	
	

}
