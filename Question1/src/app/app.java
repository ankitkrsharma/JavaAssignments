package app;

import model.FoodItem;
import model.NonVegItem;
import model.Order;
import model.VegItem;

public class app {

    public static void main(String[] args) {

        try {

            // Creating object class to stpre food items

            Order order = new Order();

            //Creating object of child class using new

            //Performing Upcasting to store in List<FoodItem>

            FoodItem item1 = new VegItem(1, "Aloo", 100);
            FoodItem item2 = new NonVegItem(2, "Fish", 200);
            FoodItem item3 = new VegItem(3, "Onion", 300);

            //storing in list 

            order.addItem(item1);
            order.addItem(item2);
            order.addItem(item3);

            //Calling calculateBill() to get total bill

            double bill = order.calculateTotalBill();

            //Print total bill

            System.out.println("Total Bill: " + bill);

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid input: " + e.getMessage());

        } catch (IllegalStateException e) {

            System.out.println("Order error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}