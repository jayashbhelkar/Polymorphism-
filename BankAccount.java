package interfaces;

public interface BankAccount {

	void deposit(double amount , int pin);
	
	void withdraw(double amount , int pin);
	
	double displayBalance(int pin);
	
	void printAccountDetails();
}
