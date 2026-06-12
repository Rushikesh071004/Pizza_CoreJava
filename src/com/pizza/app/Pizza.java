package com.pizza.app;

public class Pizza {
	private double price;
	private boolean veg;
	private double extraCheese= 99.99;
	private double extraToppings=150.00; 
	private double addCoke=229.99;
	private double takeAways=20;
	private double basePizzaPrice;
	private boolean isExtraCheeseAdded=false;
	private boolean isExtraToppingsAdded=false;
	private boolean iscoke=false;
	private boolean isTakeAwayAdded=false;
	
	
	public Pizza(boolean veg) {
		super();
		this.veg = veg;
		
		if (this.veg) {
			this.price=299.00;
		}
		else {
			this.price=499.00;
		}
		basePizzaPrice=this.price;
		
	}
	public void addExtraCheese() {
		isExtraCheeseAdded=true;
		this.price=this.price+extraCheese;
		
	}
	public void addExtraToppings() {
		isExtraToppingsAdded=true;
		this.price=this.price+extraToppings;
		
	}
	public void addAnCoke() {
		iscoke=true;
		this.price=this.price+addCoke;
		
	}
	public void takeAway() {
		isTakeAwayAdded=true;
		this.price=this.price+takeAways;
		
	}
	public void getBill() {
		String bill="";
		System.out.println("Pizza: "+ basePizzaPrice);
		if(isExtraCheeseAdded) {
			bill+="Extra Cheese Added: "+extraCheese+"\n";
		}
		if(isExtraToppingsAdded) {
			bill+="Extra Toppings Added: "+extraToppings+"\n";
		}
		if(iscoke) {
			bill+="Extra Cheese&Toppings Added: "+addCoke+"\n";
		}
		if(isTakeAwayAdded) {
			bill+="Take Away Opted: "+takeAways+"\n";
		}
		
		bill +="Bill:"+this.price+"\n";
		System.out.println(bill);
		
	}
	
	
}
