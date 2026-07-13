package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.BetterCode;

public class MakePayment {

    public PayStrategy payStrategy ;

    public MakePayment(PayStrategy payStrategy){
        this.payStrategy = payStrategy ;
    }

    public void Pay(){
        payStrategy.pay();
    }
}
