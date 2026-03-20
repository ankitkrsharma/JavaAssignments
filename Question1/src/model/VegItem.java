package model;

public class VegItem extends FoodItem {

    public VegItem(int id, String name, double price) {
    	
    	//contructor of parent class called
        super(id, name, price);
    }
    
    
    
    //overriding calculate discount method
    
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }
}