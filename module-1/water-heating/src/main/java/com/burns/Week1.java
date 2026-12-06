
/*
 * Name: Christopher Burns
 * Date: December 6, 2026
 * Course: CSD-402
 * Assignment: Module 1
 * Purpose: Calculate the energy required to heat water
 * from an initial temperature to a final temperature.
 */

package com.burns;

import java.util.Scanner;

public class Week1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Specific heat capacity of water in J/(kg * C).
        final double SPECIFIC_HEAT = 4184.0;

        // Display the program heading.
        System.out.println("Water Heating Energy Calculator");
        System.out.println("--------------------------------");

        // Prompt the user for the mass of water.
        System.out.print("Enter the mass of water in kilograms: ");
        double waterMass = input.nextDouble();

        // Prompt the user for the initial temperature.
        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = input.nextDouble();

        // Prompt the user for the final temperature.
        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = input.nextDouble();

        // Calculate the energy required to heat the water.
        double energy = waterMass *
                (finalTemperature - initialTemperature) * SPECIFIC_HEAT;

        // Display the calculated energy in joules.
        System.out.printf("%nEnergy required: %,.2f joules%n", energy);

        input.close();
    }
}
