package qaThreads;

public class BookShop {
	private int credit = 10;

    public int getCredit() {
        return this.credit;
    }

    public void buyBook() {

        this.credit -= 5;

        if (this.credit < 0) {
            System.out.println("Charge: £" + Math.abs(this.credit));
        }
    }
}