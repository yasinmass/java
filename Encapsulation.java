package oops;

class bank{
	private double balance;
	public void deposite(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("balance: "+balance);
		}
		else {
			System.out.println("Invalid deposite");
		}
	}
	
	public void withdraw(double amount) {
		if(amount<balance) {
			balance-=amount;
			System.out.println("balance: "+balance);
		}
		else {
			System.out.println("Insufficient amount and balance : "+balance);
		}
	}
	
	public double getbalance() {
		return balance;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bank b1= new bank();
		b1.deposite(5000);
		b1.withdraw(2000);
		System.out.println("access private variable balance : "+b1.getbalance());	
	}
	

}
