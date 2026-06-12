package com.pizza.app;

public class DeluxPizza extends Pizza{

	public DeluxPizza(boolean veg) {
		super(veg);
		super.addExtraCheese();
		super.addExtraToppings();
		super.addAnCoke();
		
	}

	@Override
	public void addExtraCheese() {
	}

	@Override
	public void addExtraToppings() {
	}

	@Override
	public void addAnCoke() {
	}
	
	
	

}
