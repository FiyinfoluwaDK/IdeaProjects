import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotificationChannelsTest {

    @Test
    public void testThatEmailChannelReturnsEmailObject() {

        Notification notification = NotificationChannels.EMAIL.notification();

        assertInstanceOf(Email.class, notification);
    }

    @Test
    public void testThatSMSChannelReturnsSMSObject() {

        Notification notification = NotificationChannels.SMS.notification();

        assertInstanceOf(SMS.class, notification);
    }

    @Test
    public void testThatPushNotificationChannelReturnsPushNotificationObject() {

        Notification notification =
                NotificationChannels.PUSH_NOTIFICATION.notification();

        assertInstanceOf(PushNotification.class, notification);
    }



}