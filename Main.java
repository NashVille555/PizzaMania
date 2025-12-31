package bill;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("------ Pizzamania Bill Generator App ------");
        System.out.println("1. Veg Pizza");
        System.out.println("2. Non-Veg Pizza");

        int ch = sc.nextInt();

        System.out.println("Enter Size (1.Small  2.Medium  3.Large)");
        int size = sc.nextInt();

        pizza p;

        if (ch == 1)
            p = new pizza(true, size);
        else if (ch == 2)
            p = new pizza(false, size);
        else {
            System.out.println("Invalid choice");
            return;
        }

        p.extraCheeseAdded();
        p.extraToppingsAdded();
        p.takeAway();
        p.isSoftDrinks();
        p.printBill();
    }
}
