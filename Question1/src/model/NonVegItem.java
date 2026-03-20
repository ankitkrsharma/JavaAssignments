package model;
public class NonVegItem extends FoodItem {

    public NonVegItem(int id, String name, double price) {
    	//constructor of parents class called
        super(id, name, price);
    }
    
    
    //overriding calculate discount method
    
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}