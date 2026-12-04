package lab10b;

public class Account implements Comparable<Account> {

    private int id;
    private double balance;
    private String owner;

    public Account(int id, String owner, double balance) {
        this.id = id;
        this.balance = balance;
        this.owner = owner;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public String getDetails() {
        return "ID: " + id + ", Owner: " + owner + ", Balance: £" + balance;
    }

    @Override
    public int compareTo(Account other) {
        return this.owner.compareTo(other.owner);
        //return (int) (this.balance - other.balance);
        //return Integer.compare(this.id, other.id);
    }

}
