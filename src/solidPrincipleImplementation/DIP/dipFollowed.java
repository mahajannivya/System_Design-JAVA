package solidPrincipleImplementation.DIP;

interface Notification {
    void send();
}

class EmailNotifications implements Notification {

    public void send() {
        System.out.println("Sending Email Notification");
    }
}

class SMSNotification implements Notification {

    public void send() {
        System.out.println("Sending SMS Notification");
    }
}

class NotificationServices{

    private Notification notification;

    NotificationServices(Notification notification) {
        this.notification = notification;
    }

    void notifyUser() {
        notification.send();
    }
}

public class dipFollowed {
    public static void main(String[] args) {

        Notification email = new EmailNotifications();

        NotificationServices service = new NotificationServices(email);
        service.notifyUser();

        Notification sms = new SMSNotification();

        NotificationServices smsService = new NotificationServices(sms);
        smsService.notifyUser();
    }
}