package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        homeScreen();    }

    private static void homeScreen() {
        Scanner myscanner = new Scanner(System.in);

        boolean running = true;

        do {
            System.out.println("\n====HomeScreen===");
            System.out.println("1) New Order");
            System.out.println("0) Exit the application");
            System.out.print("Please choose a option: ");

           String choice = myscanner.nextLine();

            switch (choice){
                case "1":
                    orderScreen();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid, pick 1 or 0.");
            }
        }while (running);
    }

    private static void orderScreen() {

    }
}

