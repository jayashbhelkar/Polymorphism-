package interfaces;

public class BankDriver {

	public static void main(String[] args) {
		
		BankAccount a1 = new SavingsAccount("Jayash Bhelkar", 98643842468l, 0, 424424);
		
		a1.printAccountDetails();
		
		a1.withdraw(2000, 424424);
		
		a1.withdraw(0, 233);
		
		a1.deposit(4000, 424425);
		
		a1.deposit(4000, 424424);
		
		System.out.println(a1.displayBalance(424424));
	}
}
