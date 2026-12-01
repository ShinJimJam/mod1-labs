package lab6a;

public class Account {
	
	int id;
    double balance;
    String owner;
    
    public Account(int id, double balance, String owner) {
        this.id = id;
        this.balance = balance;
        this.owner = owner;
    }
    
    public void withdraw(double amount) {
    	balance = balance - amount;
        if (balance < 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }
    }
    
    public void deposit(double amount) {
    	balance = balance + amount;
    }
    
    public void close() {
    	System.out.println("Account " + id + " is closed");
    }
    
    public String getDetails() {
        return "Account ID: " + id + ", Balance: £" + balance + ", Owner: " + owner;
    }
    
}
