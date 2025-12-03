
package project;

import java.util.Scanner;

public class Atm_Machine {
	
	public static void main (String[] args) {
		AtmOperationInterf op =new AtmOperationImpl();
		int atmnumber =12345;
		int atmpin = 1223;
		Scanner scan = new Scanner(System.in);
		System.out.println("Welcome");
		System.out.println("Enter Atm Number : ");
      
	   int atmNumber=scan.nextInt();	
       System.out.println("Enter your Pin :");
       int pin=scan.nextInt();
       if(atmnumber==atmNumber && atmpin==pin){
    	   while(true) {
    	   System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit Amount\n4.View Statement\n5.Exit  ");
    	   System.out.println("Enter Choice :");
    	   int ch=scan.nextInt();
    	   if(ch==1) {
    		 op.viewBalance();    
    	   }
    	   else if(ch==2) {
    		      System.out.println("Enter  Amount to Withdraw");
    		      double withdrawAmount =scan.nextDouble();
    		      op.withdrawAmount(withdrawAmount);
    	   }
    	   else if(ch==3) {
    		    System.out.println("Enter Amount to Deposit :");
    		    double depositAmount=scan.nextDouble();//5000
    		    op.depositAmount(depositAmount);
    	   }
    	   else if(ch==4) {
    		   op.viewStatement();
    	   }
    	   else if(ch==5) {
    		   System.out.println("collect your Atm card\n Thnk you");
    		   System.exit(0);
    	   }
    	   else {
    		   System.out.println("Please Enter correct Choice");
    	   }
         }
       }
       else {
    	   System.out.println("Incorrect  Account Number or pin");
    	   System.exit(0);
       }
       
       
	}

}
