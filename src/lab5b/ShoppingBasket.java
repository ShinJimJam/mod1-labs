package lab5b;

import java.util.ArrayList;

public class ShoppingBasket {
	
	private ArrayList<ShoppingBasketItem> items = new ArrayList<>();
	
	public void add(ShoppingBasketItem item) {
		items.add(item);
		
	}
	 
    public void displayItems() {

        for (ShoppingBasketItem item : items) {
            System.out.println(item.getDetails());
        }
    }
}