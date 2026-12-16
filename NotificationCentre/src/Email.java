public class Email implements Notification {

    private String message;
    private String feedback;


    @Override
    public void provideMessage(String message) {
        this.message = message;
    }

    @Override
    public void sendNotification() {
        System.out.println("Sending email...");
        System.out.println(message);

        feedback = "Email sent successfully!";
    }

    @Override
    public String getDeliveryFeedback() {
        return feedback;
    }
}

