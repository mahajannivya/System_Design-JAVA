package solidPrincipleImplementation.LSP;

class bird {
    void fly(){
        System.out.println("Birds can fly");
    }
    void eat(){
        System.out.println("Birds can eat");
    }
}
class parrot extends bird{
    @Override
    void fly(){
        super.fly();
    }
    @Override
    void eat(){
        super.eat();
    }
}
class pengiun extends bird{


    @Override
    void fly(){
        throw new RuntimeException("Penguins cannot fly");// does not get parent class behaviour
    }
    @Override
    void eat(){
        super.eat();
    }
}
public class lspViolated {
    public static void main(String[] args) {
       parrot p=new parrot();
       p.fly();
       p.eat();

       pengiun n=new pengiun();
       n.eat();
       n.fly();
    }
}
