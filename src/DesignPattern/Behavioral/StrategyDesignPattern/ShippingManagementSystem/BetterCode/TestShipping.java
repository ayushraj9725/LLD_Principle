package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.BetterCode;

import java.util.Scanner;

public class TestShipping {

    public static void main(String args[]){

       // here we don't need to check type at runtime it will be fetch based on the demand

        CostCalculator expressShipping = new ExpressShipping(); // or new StandardShipping();
        CostCalculator standardShipping = new StandardShipping();
        CostCalculator droneShipping = new DroneShipping();

        ShippingManager shippingManager = new ShippingManager(droneShipping);

        double cost = shippingManager.getCost(15);
        System.out.println("Final cost is this : "+cost);

    }
}
