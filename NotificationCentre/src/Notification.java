public interface Notification {

    void provideMessage(String message);

    void sendNotification();

    String getDeliveryFeedback();

}