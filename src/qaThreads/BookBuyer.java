package qaThreads;


public class BookBuyer implements Runnable {

    private final BookShop account = new BookShop();

    public static void main(String[] args) {

        BookBuyer bb = new BookBuyer();

        Thread buyer1 = new Thread(bb);
        Thread buyer2 = new Thread(bb);
        Thread buyer3 = new Thread(bb);

        buyer1.setName("Sam");
        buyer2.setName("Chris");
        buyer3.setName("Alex");

        buyer1.start();
        buyer2.start();
        buyer3.start();
    }

    public void run() {

        String name = Thread.currentThread().getName();
        int credit;

        while (true) {

            credit = account.getCredit();

            System.out.println(name + " checks credit: " + credit + " pounds.");

            if (credit < 5) {
                break;
            }

            System.out.println(name + " buys book.");

            account.buyBook();
        }
    }
}