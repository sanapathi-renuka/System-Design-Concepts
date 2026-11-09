package Abstraction;
// install JDK to run this code:
// JDK INSTALLER FROM ORACLE-> SET ENV VARIABLE - Path - to jdk-version/bin
// to run: compile: javac Abstraction.java
// run: java Abstraction


// PROBLEM: with this approach is that if we want to add a new payment type, 
// we have to modify the PaymentService class, which violates the Open/Closed Principle.
// class PaymentService {

//     public void processPayment(String type, double amount) {

//         if (type.equals("UPI")) {
//             // UPI payment implementation
//         }
//         else if (type.equals("CARD")) {
//             // Card payment implementation
//         }
//         else if (type.equals("PAYPAL")) {
//             // PayPal payment implementation
//         }
//     }
// }

//SOLUTION----------------------------------------------------------------------------
interface IPaymentProcessor {
    void pay(double amount);
}
//----------------------------------------------------------------------------
class UpiPayment implements IPaymentProcessor {

    public void pay(double amount) {
        System.out.println("Processing UPI payment: " + amount);
    }
}

class CardPayment implements IPaymentProcessor {

    public void pay(double amount) {
        System.out.println("Processing Card payment: " + amount);
    }
}

class PaypalPayment implements IPaymentProcessor {

    public void pay(double amount) {
        System.out.println("Processing PayPal payment: " + amount);
    }
}

//----------------------------------------------------------------------------


class PaymentService {

    private IPaymentProcessor processor;

    PaymentService(IPaymentProcessor processor) {
        this.processor = processor;
    }

    public void process(double amount) { // Don't know which payment type, and its implementation
        processor.pay(amount);
    }
}

//Usage:
public class AbstractionWithInterface {

    public static void main(String[] args) {

        IPaymentProcessor paypal = new PaypalPayment();

        PaymentService service = new PaymentService(paypal);

        service.process(2000);
    }
}

// OUTPUT:
// Processing PayPal payment: 2000.0