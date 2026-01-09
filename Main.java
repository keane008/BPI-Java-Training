package m4.activity.one;

public class Main {

	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount();
		
		System.out.println("==== Bank Account Name System ====");
		
		BankAccount.testCase("ACC-001");
		BankAccount.testCase("ACC-999");
	}
}