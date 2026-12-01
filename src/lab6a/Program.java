package lab6a;

public class Program {

	public static void main(String[] args) {
		
		Account account = new Account(123, 100.00, "James");
		
		account.withdraw(50);
		System.out.println(account.getDetails());
		
		try {
		    account.withdraw(60);
		    System.out.println(account.getDetails());
		} catch (IllegalArgumentException e) {
		    System.out.println("Unable to withdraw: " + e.getMessage());
		} finally {
		    account.close();
		}
	}
}