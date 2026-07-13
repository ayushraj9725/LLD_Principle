package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.BetterCode;

public class Main {

    public static void main(String args[]){

        // now we are using payment strategy and pay
        // what it is doing , at runtime we are invoking the method using which i want to pay with

        PayStrategy payStrategy1 = new DebitCardPay();
        MakePayment makePayment = new MakePayment(payStrategy1);
        makePayment.Pay();

        /*
        PayStrategy payStrategy1 = new CreditCardPay();
        payStrategy1.pay();

        PayStrategy payStrategy2 = new DebitCardPay();
        payStrategy2.pay();

        PayStrategy payStrategy3 = new UPIPay();
        payStrategy3.pay();
        */

    }
}
