package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.BetterCode;

public class DebitCardPay implements PayStrategy{
    @Override
    public void pay() {
        System.out.println("Paying with Debit Card !");
    }
}
