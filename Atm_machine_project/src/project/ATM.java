package project;

public class ATM {
 private double balance;
 private double depositAmount;
 private double withdrawAmount;
 
 // contructor
 public ATM() {
	 
 }
 //Getter And Setter
 public double getBalance() {
	 return balance;
 }
 public double getDepositAmount() {
	return depositAmount;
 }
 public void setDepositAmount(double depositAmount) {
	this.depositAmount = depositAmount;
	
 }
 public double getWithdrawAmount() {
	return withdrawAmount;
 }
 public void setWithdrawAmount(double withdrawAmount) {
	this.withdrawAmount = withdrawAmount;
 }
 public void setBalance(double balance) {
	this.balance = balance;
 }
 
}
