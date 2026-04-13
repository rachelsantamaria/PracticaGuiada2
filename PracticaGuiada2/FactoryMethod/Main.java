package FactoryMethod;

public class Main {
    public static void main(String[] args) {
    PaymentCreditCardCreator creditCardPaymentCreator = new PaymentCreditCardCreator();
    PaymentPaypalCreator paypalPaymentCreator = new PaymentPaypalCreator();

    Payment paymentByCreditCard = creditCardPaymentCreator.createPayment();
    Payment paymentByPaypal = paypalPaymentCreator.createPayment();

    paymentByCreditCard.processPayment();
    paymentByPaypal.processPayment();
    }  
}
