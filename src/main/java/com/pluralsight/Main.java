package com.pluralsight;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import static javax.swing.text.StyleConstants.Size;

public class Main {
    public static void main(String[] args) {
        homeScreen();
    }

    private static void homeScreen() {
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n====HomeScreen===");
            System.out.println("1) New Order");
            System.out.println("0) Exit the application");
            System.out.print("Please choose a option: ");

            String choice = myscanner.nextLine();

            switch (choice) {
                case "1":
                    orderScreen();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid, pick 1 or 0.");
            }
        } while (running);
    }

    private static void orderScreen() {
        Scanner myScanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n===OrderScreen===");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Please choose an option: ");

            String option = myScanner.nextLine();

            switch (option) {
                case "1":
                    addPizza();
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addGarlicKnots();
                    break;
                case "4":
                    checkout();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("\nPlease choose 1 through 0! ");
            }
        } while (running);

    }

    private static void addGarlicKnots() {
        Order order = new Order();
        Scanner myscanner = new Scanner(System.in);

        System.out.print("Would you like to order garlic knots? ");
        String option = myscanner.nextLine().toUpperCase();


        if (option.equals("YES")) {
            GarlicKnots garlicKnots = new GarlicKnots();
            order.addGarlicKnots(garlicKnots);
        } else {
            System.out.println("Garlic knots not added.");
        }

        System.out.println("Total price: $" + order.getTotal());
    }

    private static void addDrink() {
        Order order = new Order();
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\nPick a size for your drink:");
            System.out.println("1) Small");
            System.out.println("2) Medium");
            System.out.println("3) Large");
            System.out.println("X) Exit");
            System.out.print("Choose an option: ");
            String choice = myscanner.nextLine().toUpperCase();

            switch (choice) {
                case "1":
                    System.out.print("Pick a flavor drink(Coke/Sprite/DP): ");
                    String flavor = myscanner.nextLine().toUpperCase();

                    if (flavor.equals("COKE") || flavor.equals("SPRITE") || flavor.equals("DP")) {
                        Drink drink = new Drink(com.pluralsight.Size.SMALL, flavor);
                        order.addDrink(drink);

                        System.out.println("Added: " + drink.getSize() + " " + drink.getFlavor());
                        System.out.println("Total Price: $" + order.getTotal());
                    } else {
                        System.err.println("Invalid flavor. Please choose Coke, Sprite or DP!");
                    }
                    break;
                case "2":
                    System.out.print("Pick a flavor drink(Coke/Sprite/DP): ");
                    String flavor1 = myscanner.nextLine().toUpperCase();

                    if (flavor1.equals("COKE") || flavor1.equals("SPRITE") || flavor1.equals("DP")) {
                        Drink drink = new Drink(com.pluralsight.Size.MEDIUM, flavor1);
                        order.addDrink(drink);

                        System.out.println("Added: " + drink.getSize() + " " + drink.getFlavor());
                        System.out.println("Total Price: $" + order.getTotal());
                    } else {
                        System.err.println("Invalid flavor. Please choose Coke, Sprite or DP!");
                    }
                    break;
                case "3":
                    System.out.print("Pick a flavor drink(Coke/Sprite/DP): ");
                    String flavor2 = myscanner.nextLine().toUpperCase();

                    if (flavor2.equals("COKE") || flavor2.equals("SPRITE") || flavor2.equals("DP")) {
                        Drink drink = new Drink(com.pluralsight.Size.LARGE, flavor2);
                        order.addDrink(drink);

                        System.out.println("Added: " + drink.getSize() + " " + drink.getFlavor());
                        System.out.println("Total Price: $" + order.getTotal());
                    } else {
                        System.err.println("Invalid flavor. Please choose Coke, Sprite or DP!");
                    }
                    break;
                case "X":
                    running = false;
                    break;

                default:
                    System.err.println("Invalid size entered. Please choose (1)Small, (2)Medium, or (3)Large.");
            }
        } while (running);

    }

    private static void addPizza() {
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n***PIZZA SCREEN***");
            System.out.println("1) Pizza Size");
            System.out.println("2) Crust type");
            System.out.println("3) Pizza Topping");
            System.out.println("0) Back To Order Screen");
            System.out.print("Pick an option: ");

            String input = myscanner.nextLine().toUpperCase();

            switch (input) {
                case "1":
                    pizzaSize();
                    break;
                case "2":
                    pizzaCrust();
                    break;
                case "3":
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.err.println("Not an option please choose 1 through 3!!");
            }
        } while (running);



      //  Pizza pizza = new Pizza(com.pluralsight.Size.LARGE);
      //  order.addPizza(pizza);

      //  order.addPizza(pizza);
      //  System.out.println(order.getTotal());


    }

    private static void pizzaCrust() {
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n***CRUST SCREEN***");
            System.out.println("1) Thin");
            System.out.println("2) Regular");
            System.out.println("3) Thick");
            System.out.println("4) Cauliflower");
            System.out.println("0) Back");
            System.out.print("Select a crust type: ");

            String type = myscanner.nextLine().toUpperCase();

            switch (type) {
                case "1":
                    Crust thin = Crust.THIN;
                    System.out.println("Crust type is added: " + thin);
                    break;
                case "2":
                    Crust regular = Crust.REGULAR;
                    System.out.println("Crust type is added: " + regular);
                    break;
                case "3":
                    Crust thick = Crust.THICK;
                    System.out.println("Crust type is added: " + thick);
                    break;
                case "4":
                    Crust cauli = Crust.CAULIFLOWER;
                    System.out.println("Crust type is added: " + cauli);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.err.println("Pick a Crust Type!");
            }
        }while (running);





    }

    private static void pizzaSize() {
        Order order = new Order();
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n***PIZZA SIZE***");
            System.out.println("1) Small Pie--- $8.50");
            System.out.println("2) Medium Pie--- $12.0");
            System.out.println("3) Large Pie--- $16.50");
            System.out.println("0) Back To Pizza Screen");
            System.out.print("Select Your Pie Size! : ");

            String pick = myscanner.nextLine().toUpperCase();

            switch (pick) {
                case "1":
                    Pizza pizzaSize =   new Pizza(com.pluralsight.Size.SMALL);
                    order.addPizza(pizzaSize);
                    System.out.println("Added To Order: " + pizzaSize.getSize() + " " + pizzaSize.getPrice());
                    break;
                case "2":
                    Pizza pizzaSize1 = new Pizza(com.pluralsight.Size.MEDIUM);
                    order.addPizza(pizzaSize1);
                    System.out.println("Added To Order: " + pizzaSize1.getSize() + " " + pizzaSize1.getPrice());
                    break;
                case "3":
                    Pizza pizzaSize2 = new Pizza(com.pluralsight.Size.LARGE);
                    order.addPizza(pizzaSize2);
                    System.out.println("Added To Order: " + pizzaSize2.getSize() + " " + pizzaSize2.getPrice());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.err.println("PICK A PIE SIZE PLEASE 1) Small / 2) Medium / 3) Large!!!");
            }
        } while (running);







    }

    private static void checkout() {

    }
}

