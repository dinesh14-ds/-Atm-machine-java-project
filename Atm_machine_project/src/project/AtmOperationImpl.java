package project;

import java.util.HashMap;

public class AtmOperationImpl  implements AtmOperationInterf{

	ATM atm=new ATM();
	HashMap<Double,String> ministat = new 	HashMap<Double,String>();
	@Override
	public void viewBalance() {
	
		System.out.println("Available Balance : " +atm.getBalance());
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%500==0) {
		if(withdrawAmount<=atm.getBalance()) {
			ministat.put(withdrawAmount," Amount Withdrawn ");
			System.out.println("collect the cash " + withdrawAmount);
			atm.setBalance( atm.getBalance() - withdrawAmount);
			 viewBalance();
		}
		else {
			System.out.println(" Insufficient Balance !!");
		 }
		}
		else {
			System.out.println("Please  Enter the Amount in Multple of 500");
		}
	}

	@Override
	public void depositAmount(double depositAmount) {
		ministat.put(depositAmount," Amount Deposited ");
		System.out.println(depositAmount+"  Deposited Successfully!");
		atm.setBalance( atm.getBalance() +depositAmount);
		viewBalance();
	}
 


	@Override
	public void viewStatement() {
		// TODO Auto-generated method stub
		for(HashMap.Entry<Double,String> m:ministat.entrySet()) {
			System.out.println(m.getValue() +" :"+m.getKey());
			
		}
		System.out.println("Available Balance : " + atm.getBalance());
		
	}
  
}
