package payment;

public class CashPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Cash on Delivery selected!");
        System.out.println("Amount to Pay: Rs." + amount);
    }
}