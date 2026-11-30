
abstract class Payment {

    // Abstract method
    abstract void makePayment();

    // Concrete method
    void displaymessage() {
        System.out.println("Payment Information:");
    }
}

// Child class 1
class UPIPayment extends Payment {

    @Override
    void makePayment() {
        System.out.println("Payment done using UPI");
    }
}

// Child class 2
class CreditCardPayment extends Payment {

    @Override
    void makePayment() {
        System.out.println("Payment done using Credit Card");
    }
}

// Child class 3
class NetBankingPayment extends Payment {

    @Override
    void makePayment() {
        System.out.println("Payment done using Net Banking");
    }
}

// Main class
public class PaymentSystem {

    public static void main(String[] args) {

        // Runtime Polymorphism
        Payment p;

        // UPI Payment
        p = new UPIPayment();
        p.displaymessage();
        p.makePayment();

        System.out.println();

        // Credit Card Payment
        p = new CreditCardPayment();
        p.displaymessage();
        p.makePayment();

        System.out.println();

        // Net Banking Payment
        p = new NetBankingPayment();
        p.displaymessage();
        p.makePayment();
    }
}
