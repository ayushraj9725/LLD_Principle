package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.ProblematicCode;

import java.util.Scanner;

public class TestShipping {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the provider : ");
        String provider = sc.nextLine();
        System.out.println("Enter the weight : ");
        double weight = sc.nextDouble();

        // now call the shippingCalculator shipping cost method
        // we don't need to make instance because we have declared method as static

        double cost = ShippingCalculator.shippingCost(provider,weight);
        System.out.println("Your cost will be this : "+cost);

    }
}
