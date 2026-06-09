public class Main {

    public static void main(String[] args) {

        PaymentMethod payment =
                new CreditCard();

        EmailNotifier notifier =
                new EmailSystem();

        OrderService order =
                new OrderService(
                        payment,
                        notifier);

        order.processOrder(500000);

        if(payment instanceof Refundable) {
            ((Refundable) payment)
                    .refund(100000);
        }
    }
}