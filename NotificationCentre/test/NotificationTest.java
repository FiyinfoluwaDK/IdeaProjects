import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationTest {

    @Test
    public void testThatEmailNotificationWasSentSuccessfully() {

        Notification notification = new Email();

        notification.provideMessage("Your order has been shipped.");

        notification.sendNotification();

        assertEquals(
                "Email sent successfully!",
                notification.getDeliveryFeedback()
        );
    }

    @Test
    public void testThatSMSNotificationWasSentSuccessfully() {

        Notification notification = new SMS();

        notification.provideMessage("Your appointment is tomorrow.");

        notification.sendNotification();

        assertEquals(
                "SMS sent successfully!",
                notification.getDeliveryFeedback()
        );
    }

    @Test
    public void testThatPushNotificationWasSentSuccessfully() {

        Notification notification = new PushNotification();

        notification.provideMessage("You have a new message.");

        notification.sendNotification();

        assertEquals(
                "Push Notification sent successfully!",
                notification.getDeliveryFeedback()
        );
    }


    }

