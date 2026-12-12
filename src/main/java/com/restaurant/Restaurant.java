
package com.restaurant;

public class Restaurant {

    public double calculateTotal(double price, int quantity) {

        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Invalid price or quantity");
        }

        return price * quantity;
    }

    public String getRestaurantName() {
        return "Food Paradise";
    }

    public static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        System.out.println("Restaurant: " + restaurant.getRestaurantName());

        double total = restaurant.calculateTotal(150, 2);

        System.out.println("Total Bill: Rs. " + total);
    }
}
