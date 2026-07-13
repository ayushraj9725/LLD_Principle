package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.BetterCode;

public class ShippingManager {

    // this class is handling the cost calculation based on the
    // making strategy to use calculator method at run time based on the instance type

    private final CostCalculator costCalculator ;

    public ShippingManager(CostCalculator costCalculator){
        this.costCalculator = costCalculator ;
    }

    // this will return the cost after calculating the cost of particular shipping method
    public double getCost(double weight){
        return costCalculator.calculator(weight);
    }
}
