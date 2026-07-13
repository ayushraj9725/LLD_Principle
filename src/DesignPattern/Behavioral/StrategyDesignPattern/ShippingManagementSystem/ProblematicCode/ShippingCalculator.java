package DesignPattern.Behavioral.StrategyDesignPattern.ShippingManagementSystem.ProblematicCode;


public class ShippingCalculator {

    public static double shippingCost(String provider,double weight){

        if(provider.equals("Standard")){
            StandardShipping standardShipping = new StandardShipping();
            return standardShipping.calculator(weight);
        }

        else if(provider.equals("Express")){
            ExpressShipping expressShipping = new ExpressShipping();
            return expressShipping.calculator(weight);
        }

        // if in future we will have drone shipping we will have to change this class
        // which violate the SO Principle
        // so we need to re-design it again in more maintainable manner

        return 0 ; // return 0 if nothing get in provider
    }
}
