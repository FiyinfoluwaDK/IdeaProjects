public enum NotificationChannels {

    EMAIL {
        @Override
        public Notification notification() {
            return new Email();
        }
    },

    SMS {
        @Override
        public Notification notification() {
            return new SMS();
        }
    },

    PUSH_NOTIFICATION {
        @Override
        public Notification notification() {
            return new PushNotification();
        }
    };

    public abstract Notification notification();

}