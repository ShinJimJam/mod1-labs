package lab5b;

public class ShoppingBasketItem {
	
	String productName;
	int quantity;
	double price;
	
	public ShoppingBasketItem(String productName, int quantity, double price) {
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}
	
	public String getDetails() {
		return productName + " | Quantity: " + quantity + " | Price: £" + price;
	}
}