package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.ProblematicCode;

public class StandardShipping {

    public double calculator(double weight){
        return weight * 15 ; // per kg the shipping cost will be 15 rs as standard
    }

}
