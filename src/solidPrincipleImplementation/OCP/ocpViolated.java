package solidPrincipleImplementation.OCP;


class Payment {
    //violated OCP cuz if i had to add the credit card i have to edit this code
    void pay(String type) {

        if (type.equals("UPI")) {
            System.out.println("Payment through UPI");
        }
        else if (type.equals("CARD")) {
            System.out.println("Payment through Card");
        }
    }
}
public class ocpViolated {
    public static void main(String[] args) {
        Payment p=new Payment();
        p.pay("UPI");
    }
}
