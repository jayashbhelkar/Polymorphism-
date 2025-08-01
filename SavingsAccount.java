package interfaces;

public class SavingsAccount implements BankAccount {
	
	String name; 
	long accno;
	double balance;
	int pin;
	
	public SavingsAccount() {
		// TODO Auto-generated constructor stub
	}

	public SavingsAccount(String name, Long accno, double balance, int pin) {
		super();
		this.name = name;
		this.accno = accno;
		this.balance = balance;
		this.pin = pin;
	}
	
	private boolean pinVarification(int enterPin) {
		
		return pin==enterPin;
	}
	
	@Override
	public void deposit(double amount, int pin) {
		
		if (pinVarification(pin)) {
			
			if (amount > 0) {
				
				balance += amount;
				
				System.out.println("Amount Credited Successfully!");
				
			} else {

				System.out.println("Invalid Amount Number!");
			}
		}
		else {
			System.out.println("Incorrect Pin!");
		}
	}
	
	@Override
	public void withdraw(double amount, int pin) {
		
	if (pinVarification(pin)) {
			
			if ( balance > (amount-1000)&& amount > 0) {
				
				balance -= amount;
				
				System.out.println("Amount Debited Successfully!");
				
			} else {

				System.out.println("Insufficient Balance!");
			}
		}
		else {
			System.out.println("Incorrect Pin!");
		}
	}
	
	@Override
	public double displayBalance(int pin) {
		
		if (pinVarification(pin)) {
			return balance;
		} else {

			System.out.println("Incorrect Pin");
			
			return 0.0;
		}
	}
	
	@Override
	public void printAccountDetails() {
		System.out.println("Account Holder Name : "+name);
		System.out.println("Account Number : "+accno);
	}
	

}
