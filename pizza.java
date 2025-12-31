package bill;

import java.util.Scanner;

public class pizza {

    private boolean veg;
    private int size;

    private boolean isExtraCheeseAdded;
    private boolean isExtraToppingsAdded;
    private boolean takeAway;
    private boolean isSoftDrinks;

    private double price;

    // Prices
    double smallvegPrice = 150;
    double mediumvegPrice = 300;
    double largevegPrice = 500;

    double smallnonvegPrice = 200;
    double mediumnonvegPrice = 350;
    double largenonvegPrice = 600;

    double extraCheeseCharges = 50;
    double extraToppingsCharges = 35;
    double takeAwayCharges = 20;
    double softDrinksCharges = 70;

    public pizza(boolean veg, int size) {
        this.veg = veg;
        this.size = size;

        if (veg) {
            if (size == 1) price = smallvegPrice;
            else if (size == 2) price = mediumvegPrice;
            else price = largevegPrice;
        } else {
            if (size == 1) price = smallnonvegPrice;
            else if (size == 2) price = mediumnonvegPrice;
            else price = largenonvegPrice;
        }
    }

    public void extraCheeseAdded() {
        System.out.println("Want Extra cheese (y/n)");
        Scanner sc = new Scanner(System.in);
        isExtraCheeseAdded = sc.next().equalsIgnoreCase("y");
    }

    public void extraToppingsAdded() {
        System.out.println("Want Extra Toppings (y/n)");
        Scanner sc = new Scanner(System.in);
        isExtraToppingsAdded = sc.next().equalsIgnoreCase("y");
    }

    public void takeAway() {
        System.out.println("Want Take Away (y/n)");
        Scanner sc = new Scanner(System.in);
        takeAway = sc.next().equalsIgnoreCase("y");
    }

    public void isSoftDrinks() {
        System.out.println("Want Soft Drinks (y/n)");
        Scanner sc = new Scanner(System.in);
        isSoftDrinks = sc.next().equalsIgnoreCase("y");
    }

    public void printBill() {

        double total = price;

        System.out.println("\n-------------- PizzaMania Bill ------------------\n");

        System.out.println("Base Pizza Price: Rs " + price);

        if (isExtraCheeseAdded) {
            total += extraCheeseCharges;
            System.out.println("Extra Cheese: Rs " + extraCheeseCharges);
        }

        if (isExtraToppingsAdded) {
            total += extraToppingsCharges;
            System.out.println("Extra Toppings: Rs " + extraToppingsCharges);
        }

        if (takeAway) {
            total += takeAwayCharges;
            System.out.println("Take Away: Rs " + takeAwayCharges);
        }

        if (isSoftDrinks) {
            total += softDrinksCharges;
            System.out.println("Soft Drinks: Rs " + softDrinksCharges);
        }

        System.out.println("\n-----------------------------------------------\n");
        System.out.println("Total Bill: Rs " + total);
        System.out.println("\n------------ THANK YOU !!! VISIT AGAIN ----------");
    }
}
