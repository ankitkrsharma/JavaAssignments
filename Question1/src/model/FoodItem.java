package model;

public abstract class FoodItem {
	
	//private data member
    private int id;
    private String name;
    private double price;
    
    // constructor
    public FoodItem(int id, String name, double price) {
    	 if(price <= 0){
             throw new IllegalArgumentException("Price must be greater than 0");
         }
        this.id = id;
        this.name = name;
        this.price = price;
    }
    
    //public getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    //abtracted method
    public abstract double calculateDiscount();
}
