package adapterDesignImplementation;

interface PaymentProcessor {
    void pay(double amount);
}

class ThirdPartyPayment {

    void makePayment(double amount) {
        System.out.println(
                "Payment of Rs. " + amount +
                        " processed through third-party service"
        );
    }
}

class PaymentAdapter implements PaymentProcessor {

    private ThirdPartyPayment thirdPartyPayment;

    PaymentAdapter(ThirdPartyPayment payment) {
        this.thirdPartyPayment = payment;
    }

    @Override
    public void pay(double amount) {
        thirdPartyPayment.makePayment(amount);
    }
}



public class ADI {
    public static void main(String[] args) {
        ThirdPartyPayment thirdParty =
                new ThirdPartyPayment();

        PaymentProcessor processor =
                new PaymentAdapter(thirdParty);

        processor.pay(5000);
    }
}
