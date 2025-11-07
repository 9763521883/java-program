import java.util.*;

class BankAccount{
	double accountNumber= 34983;
	double balance=0;
	double deposit=5000;
	
	
	void deposit(){
		balance = balance+deposit;
	}
	void withdraw(){
		if(balance==0){
			System.out.println("Insufficent fund");
		}
	}
	void displaybalance(){
		System.out.println("Balance is:"+balance);
	}
}
public class bank{
	public static void main(String args[]){
		BankAccount b = new BankAccount();
		b.displaybalance();
	}
}