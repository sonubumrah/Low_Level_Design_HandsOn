package BookMyShow.enums.controller;

import BookMyShow.enums.enums.PaymentMethod;

public class PaymentController {

    public void processPayment(PaymentMethod paymentMethod, double amount) {
        // Implement payment processing logic here
        System.out.println("Processing payment of " + amount + " using " + paymentMethod);

    }
}
