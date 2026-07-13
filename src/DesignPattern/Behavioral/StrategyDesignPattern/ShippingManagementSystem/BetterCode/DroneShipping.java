package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.BetterCode;

public class DroneShipping implements CostCalculator{
    @Override
    public double calculator(double weight) {
        return weight * 60;
    }
}
