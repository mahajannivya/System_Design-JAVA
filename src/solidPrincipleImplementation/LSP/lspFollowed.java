package solidPrincipleImplementation.LSP;

class birds{
    void eat(){
        System.out.println("Birds can eat");
    }
}
class Flyable extends birds{
    void fly(){
        System.out.println("Birds can fly");
    }
}

class Parrot extends Flyable{
    @Override
    void eat(){
        super.eat();
    }

    @Override
    void fly(){
        super.fly();
    }
}

class Penguin extends birds{
    @Override
    void eat(){
        super.eat();
    }
}
public class lspFollowed {
    public static void main(String[] args) {
     Parrot p=new Parrot();
     p.eat();
     p.fly();

     Penguin n=new Penguin();
     n.eat();
    }
}
