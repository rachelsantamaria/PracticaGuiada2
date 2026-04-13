package FactoryMethod;

public abstract class PaymentCreator {
    public abstract Payment createPayment();

    /*public void buySomething(){
        Payment payment = createPayment();
        payment.processPayment();
    }
        */
}
