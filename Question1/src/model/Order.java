package model;

import java.util.ArrayList;
import java.util.List;

public class Order {
	//List to stored all the objects of FoodItem
    private List<FoodItem> items = new ArrayList<>();

    
    //Method to add FoodItem object to list
    public void addItem(FoodItem item) {
    	 if(item == null){
             throw new IllegalArgumentException("Food item cannot be null");
         }
         items.add(item);
      
    }

    
    //method to calculate total bill after discount
    public double calculateTotalBill() {
    	
    	 if(items.isEmpty()){
             throw new IllegalStateException("Order is empty");
         }
        double total = 0;

        for (FoodItem item : items) {
            total += item.getPrice() - item.calculateDiscount();
        }

        return total;
    }
}
