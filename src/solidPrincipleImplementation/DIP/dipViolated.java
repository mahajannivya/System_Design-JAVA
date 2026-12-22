package solidPrincipleImplementation.DIP;

class EmailNotification {

    void sendEmail() {
        System.out.println("Sending Email Notification");
    }
}

class NotificationService {

    EmailNotification email = new EmailNotification();

    void notifyUser() {
        email.sendEmail();
    }
}

public class dipViolated {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();
        service.notifyUser();
    }
}