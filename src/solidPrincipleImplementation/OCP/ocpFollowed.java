package solidPrincipleImplementation.OCP;

interface payments{
    void pay();
}
class UPIPayment implements payments{

    @Override
    public void pay() {
        System.out.println("Payment through UPI");
    }
}
class Card implements payments{

    @Override
    public void pay() {
        System.out.println("Payment through card");
    }
}
class Cash implements payments{
    @Override
    public void pay() {
        System.out.println("Payment through cash");
    }
}
public class ocpFollowed {
    public static void main(String[] args) {
        UPIPayment u=new UPIPayment();
        u.pay();

        Card c=new Card();
        c.pay();

        Cash ch=new Cash();
        ch.pay();
    }
}
