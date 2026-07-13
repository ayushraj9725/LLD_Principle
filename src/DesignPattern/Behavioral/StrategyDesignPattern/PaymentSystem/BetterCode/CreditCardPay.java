package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.BetterCode;

public class CreditCardPay implements PayStrategy{
    @Override
    public void pay() {
        System.out.println("Paying with Credit Card !");
    }
}
