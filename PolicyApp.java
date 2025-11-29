
/*
===========================================
 SIMPLE POLICY HOLDER MANAGEMENT APPLICATION
===========================================

INSTRUCTIONS TO RUN (Windows CMD):

1. Save this file as: PolicyApp.java
2. Open CMD and go to the folder where file is stored:
      cd C:\your\folder\path
3. Compile the program:
      javac PolicyApp.java
4. Run the application:
      java PolicyApp

This file contains:
✔ Single class
✔ Main method
✔ All logic inside one file
✔ No extra classes needed
*/

import java.util.*;

public class PolicyApp {

    // Method to calculate maturity value: FV = P * (1 + 0.08)^years
    public static double calculateMaturityValue(double investment, int years) {
        return investment * Math.pow(1.08, years);
    }

    public static void main(String[] args) {

        // List to store multiple policy entries
        List<String[]> policies = new ArrayList<>();

        // Adding sample data
        policies.add(new String[]{"P101", "Rohit", "50000", "5"});
        policies.add(new String[]{"P102", "Amit", "150000", "10"});
        policies.add(new String[]{"P103", "Sneha", "200000", "7"});

        // Display maturity values
        System.out.println("===== POLICY MATURITY VALUES =====");
        for (String[] p : policies) {
            double invest = Double.parseDouble(p[2]);
            int years = Integer.parseInt(p[3]);

            double maturity = calculateMaturityValue(invest, years);

            System.out.println("Policy ID : " + p[0]);
            System.out.println("Name      : " + p[1]);
            System.out.println("Investment: " + invest);
            System.out.println("Years     : " + years);
            System.out.println("Maturity Value: " + maturity);
            System.out.println("----------------------------------");
        }

        // Find policies where investment > 1 lakh
        System.out.println("\n===== HIGH VALUE POLICIES (> 1,00,000) =====");
        for (String[] p : policies) {
            double invest = Double.parseDouble(p[2]);

            if (invest > 100000) {
                System.out.println("Policy ID : " + p[0]);
                System.out.println("Name      : " + p[1]);
                System.out.println("Investment: " + invest);
                System.out.println("----------------------------------");
            }
        }
    }
}
