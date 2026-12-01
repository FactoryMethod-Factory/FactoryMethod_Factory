package FactoryMethod_ExempleModifier;

public class FabriqueNotification {

    public static final String EMAIL = "EMAIL";
    public static final String SMS = "SMS";
    public static final String PUSH = "PUSH";

    public Notification createNotification(String type) {

        switch (type) {

            case EMAIL:
                return new NotificationEmail();

            case SMS:
                return new NotificationSms();

            case PUSH:
                return new NotificationPush();

            default:
                throw new IllegalArgumentException(
                        "Type de notification inconnu"
                );
        }
    }
}
