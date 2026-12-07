package payment;

public class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment successful using Card!");
        System.out.println("Amount Paid: Rs." + amount);
    }
}