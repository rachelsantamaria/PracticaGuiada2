package FactoryMethod;

public class PaymentCreditCardCreator extends PaymentCreator{

    @Override
    public Payment createPayment() {
       return new PaymentByCreditCard();
    }
    
}
