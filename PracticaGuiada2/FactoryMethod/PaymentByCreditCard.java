package FactoryMethod;

public class PaymentByCreditCard implements Payment {

    @Override
    public void processPayment() {
       System.out.println("You have paid with Credit Card");
    }
    
}
