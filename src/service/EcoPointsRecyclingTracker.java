package service;

import model.*;
import java.io.*;
import java.util.*;
import java.time.LocalDate;

/**
 * Main app to run the Eco-Points Recycling Tracker.
 */
public class EcoPointsRecyclingTracker {
	//This is where the rest of the code will be added
	private  static Scanner sc = new Scanner(System.in);
	private  static Map<String, Household> households = new HashMap<>(); // Task 2
	static public void main(String[] args) {
		// TODO Auto-generated method stub
		boolean running = true;
		while(running) {
			System.out.println("\n=== Eco-Points Recycling Tracker ===");
            System.out.println("1. Register Household");
            System.out.println("2. Log Recycling Event");
            System.out.println("3. Display Households");
            System.out.println("4. Display Household Recycling Events");
            System.out.println("5. Generate Reports");
            System.out.println("6. Save and Exit");
            System.out.print("Choose an option: ");
            
            String choice = sc.nextLine();
            // You will handle the choice entered here using switch(case)
         }
	}
	// Add the methods to handle each choice here

}
