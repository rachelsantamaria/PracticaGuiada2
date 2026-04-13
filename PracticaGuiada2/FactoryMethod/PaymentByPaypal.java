package FactoryMethod;

public class PaymentByPaypal implements Payment {

    @Override
    public void processPayment() {
        System.out.println("You have paid with Paypal");
    }
    
}
