package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.BetterCode;

public class UPIPay implements PayStrategy{
    @Override
    public void pay() {
        System.out.println("Paying with UPI !");
    }
}
