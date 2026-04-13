package FactoryMethod;

public class PaymentPaypalCreator extends PaymentCreator{

    @Override
    public Payment createPayment() {
        return new PaymentByPaypal();
    }
    
}
