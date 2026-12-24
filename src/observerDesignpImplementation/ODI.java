package observerDesignpImplementation;

import java.util.ArrayList;
import java.util.List;
interface Observer{
    void update(String video);
}

interface Subject{
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObserver(String video);
}

class Youtube implements Subject {

    private List<Observer> subscribers=new ArrayList<>();
    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
       subscribers.remove(observer);
    }

    @Override
    public void notifyObserver(String video) {
        for (Observer observer : subscribers) {
            observer.update(video);
        }
    }

    public void uploadVideo(String video) {
        System.out.println("New video uploaded: " + video);

        notifyObserver(video);
    }
}
class Subscriber implements Observer {

    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String video) {
        System.out.println(
                name + " received notification: " + video
        );
    }
}
public class ODI {
    public static void main(String[] args) {
        Youtube channel = new Youtube();

        Observer s1 = new Subscriber("Niya");
        Observer s2 = new Subscriber("Sam");
        Observer s3 = new Subscriber("Raj");

        channel.subscribe(s1);
        channel.subscribe(s2);
        channel.subscribe(s3);

        channel.uploadVideo("Observer Pattern in Java");
    }
}
