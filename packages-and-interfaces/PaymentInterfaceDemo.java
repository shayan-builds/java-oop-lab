
interface PaymentMethod {
    void pay(double amount);
    void refund(double amount);
}

class UpiPayment implements PaymentMethod {

    private String upiId;

    UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI: " + upiId);
    }

    public void refund(double amount) {
        System.out.println("Refunded Rs." + amount + " to UPI: " + upiId);
    }
}

class CardPayment implements PaymentMethod {

    private String cardNumber;

    CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card: " + cardNumber);
    }

    public void refund(double amount) {
        System.out.println("Refunded Rs." + amount + " to Card: " + cardNumber);
    }
}

public class PaymentInterfaceDemo {

    public static void main(String[] args) {

        PaymentMethod payment;

        payment = new UpiPayment("shayan@upi");
        payment.pay(1500);
        payment.refund(500);

        System.out.println();

        payment = new CardPayment("XXXX-XXXX-1234");
        payment.pay(2500);
        payment.refund(1000);
    }
}
