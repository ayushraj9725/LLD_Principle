package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.BetterCode;

public class ExpressShipping implements CostCalculator{

    @Override
    public double calculator(double weight) {
        return weight * 30 ;
    }
}
