public class PushNotification implements Notification {

    private String message;
    private String feedback;


    @Override
    public void provideMessage(String message) {
        this.message = message;
    }

    @Override
    public void sendNotification() {
        System.out.println("Sending Push Notification");
        System.out.println(message);

        feedback = "Push Notification sent successfully!";
    }

    @Override
    public String getDeliveryFeedback() {
        return feedback;
    }
}
