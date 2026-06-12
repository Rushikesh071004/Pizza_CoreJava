package com.pizza.app;

public class mainmethod {
	public static void main(String[] args) {
		Pizza p=new Pizza(false);
		p.addExtraCheese();
		p.addExtraToppings();
		p.addAnCoke();
		p.takeAway();
		p.getBill();
	}

}
