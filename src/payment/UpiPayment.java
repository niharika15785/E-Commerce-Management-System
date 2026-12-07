package payment;

public class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment successful using UPI!");
        System.out.println("Amount Paid: Rs." + amount);
    }
}