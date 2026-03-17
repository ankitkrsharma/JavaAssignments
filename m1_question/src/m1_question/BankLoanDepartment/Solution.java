package m1_question.BankLoanDepartment;

import java.util.*;

interface Bank {
	void assignLoans(int[] loans);
	void averageLoan();
	void maxLoan();
	void minLoan();
}
class PersonalLoanDept implements Bank {
	int loanAmounts[];
	public PersonalLoanDept(int clients) {
		// TODO Auto-generated constructor stub
		loanAmounts=new int[clients];
		Arrays.fill(loanAmounts,0);
	}

	@Override
	public void assignLoans(int[] loans) {
		// TODO Auto-generated method stub
		for(int i=0;i<loans.length && i<loanAmounts.length;i++) {
			loanAmounts[i]=loans[i];
			
		}
		System.out.println("Loans for clients processed");
		
		
	}

	@Override
	public void averageLoan() {
		// TODO Auto-generated method stub
		double avg= Arrays.stream(loanAmounts).sum()/(double)loanAmounts.length;
		System.out.printf("Average loan amount for clients is %.2f\n",avg);
	}

	@Override
	public void maxLoan() {
		// TODO Auto-generated method stub
		int max=Arrays.stream(loanAmounts).max().orElse(0);
		System.out.println("Maximum loan amount amongst clients is "+max);
		
	}

	@Override
	public void minLoan() {
		// TODO Auto-generated method stub
		int min=Arrays.stream(loanAmounts).min().orElse(0);
		System.out.println("Minimum loan amount amongst clients is "+min);
		
	}
	
}

class BusinessLoanDept implements Bank {
	int loanAmounts[];
	public BusinessLoanDept(int clients) {
		// TODO Auto-generated constructor stub
		loanAmounts=new int[clients];
		Arrays.fill(loanAmounts,0);
	}

	@Override
	public void assignLoans(int[] loans) {
		// TODO Auto-generated method stub
		for(int i=0;i<loans.length && i<loanAmounts.length;i++) {
			loanAmounts[i]=loans[i];
			
		}
		System.out.println("Loans for businesses processed");
		
		
	}

	@Override
	public void averageLoan() {
		// TODO Auto-generated method stub
		double avg= Arrays.stream(loanAmounts).sum()/(double)loanAmounts.length;
		System.out.printf("Average loan amount for businesses is %.2f",avg);
	}

	@Override
	public void maxLoan() {
		// TODO Auto-generated method stub
		int max=Arrays.stream(loanAmounts).max().orElse(0);
		System.out.println("Maximum loan amount amongst businesses is "+max);
		
	}

	@Override
	public void minLoan() {
		// TODO Auto-generated method stub
		int min=Arrays.stream(loanAmounts).min().orElse(0);
		System.out.println("Minimum loan amount amongst businesses is "+min);
		
	}
	
}





public class Solution {

    public static void main(String[] args) {
    		System.out.println("enter");

        Scanner sc = new Scanner(System.in);

        int clients = sc.nextInt();
        int businesses = sc.nextInt();

        PersonalLoanDept p = new PersonalLoanDept(clients);
        BusinessLoanDept b = new BusinessLoanDept(businesses);

        int[] clientLoans = new int[clients];
        for(int i = 0; i < clients; i++) {
            clientLoans[i] = sc.nextInt();
        }

        int[] businessLoans = new int[businesses];
        for(int i = 0; i < businesses; i++) {
            businessLoans[i] = sc.nextInt();
        }

        p.assignLoans(clientLoans);
        b.assignLoans(businessLoans);

        p.averageLoan();
        p.maxLoan();
        p.minLoan();

        b.averageLoan();
        b.maxLoan();
        b.minLoan();
    }
}