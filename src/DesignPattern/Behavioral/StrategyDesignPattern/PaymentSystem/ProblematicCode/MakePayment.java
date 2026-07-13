package DesignPattern.Behavioral.StrategyDesignPattern.PaymentSystem.ProblematicCode;

import java.util.Scanner;

public class MakePayment {

    /*
      IN this system we are tring to pay with option whatever we would get at time
      we have other different options we can select and pay
     */
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter You Payment Method : ");
        String payType = sc.nextLine();

        if(payType.equals("Debit Card")){
            DebitCardPay paying = new DebitCardPay();
            System.out.println("We are paying with : ");
            paying.pay();
        }
        else if (payType.equals("Credit Card")) {
            CreditCardPay paying = new CreditCardPay();
            System.out.println("We are paying with : ");
            paying.pay();
        }
        else if (payType.equals("UPI")) {
            UPIPay paying = new UPIPay();
            System.out.println("We are paying with : ");
            paying.pay();
        }
        // in the future we need more to pay with , again we have to change this class and do
        // you look care fully here , we have pay method in each of the classes we have duplicate redundant
        // we have some sort of same thing we are doing over and over again
        // It is violating the SOLID Principle
        // can i do it in better way , so that we can decide what to pay with at runtime and they allow me
        // yes there are strategy design pattern which allows user to do and
        // help developers to design system that is more flexible , usable , maintainable and reliable
    }
}
