package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.BetterCode;

public class StandardShipping implements CostCalculator{
    @Override
    public double calculator(double weight) {
        return weight * 15 ; // rate per kg
    }
}
