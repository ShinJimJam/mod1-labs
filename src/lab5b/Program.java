package lab5b;

import java.util.Queue;
import java.util.LinkedList;

public class Program {
	
	static Queue<ShoppingBasket> baskets = new LinkedList<>();

	public static void main(String[] args) {
		
		ShoppingBasket basket1 = new ShoppingBasket();
		ShoppingBasket basket2 = new ShoppingBasket();
		ShoppingBasket basket3 = new ShoppingBasket();
		
		basket1.add(new ShoppingBasketItem("Apples", 2, 0.50));
		basket1.add(new ShoppingBasketItem("Bread", 1, 1.20));

		basket2.add(new ShoppingBasketItem("Milk", 2, 1.10));
		basket2.add(new ShoppingBasketItem("Eggs", 6, 0.25));

		basket3.add(new ShoppingBasketItem("Bananas", 5, 0.20));
		
		baskets.add(basket1);
		baskets.add(basket2);
		baskets.add(basket3);
		
		processBaskets();
		
	}
	
	public static void processBaskets() {
		
		while (!baskets.isEmpty()) {
		    ShoppingBasket basket = baskets.poll();
	
		    System.out.println("Processing shopping basket");
		    
		    basket.displayItems();

		}

	}

}