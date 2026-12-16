public class NotificationCentre {

    public void sendNotification(Notification notification, String message) {

        notification.provideMessage(message);

        notification.sendNotification();

        System.out.println(notification.getDeliveryFeedback());

    }
}