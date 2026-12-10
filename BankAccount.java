package assign3;

public class BankAccount {
	int accountNumber;
	String holderName;
	double balance;
	
	BankAccount(){
		accountNumber = 1001;
		holderName = "Shanish";
		balance = 5000.0;
	}
	
	void DisplayAccount() {
		System.out.println("accountNumber: " + accountNumber);
		System.out.println("holderName: " + holderName);
		System.out.println("balance: " + balance);
		
	}
	
	public static void main(String[] args) {
		BankAccount obj1 = new BankAccount();
		BankAccount obj2 = new BankAccount();
		
		obj1.DisplayAccount();
		obj2.DisplayAccount();
	}

}
