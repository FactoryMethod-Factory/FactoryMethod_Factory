package FactoryMethod_ExempleModifier;

public class Client {

    public static void main(String[] args) {

        FabriqueNotification fabrique = new FabriqueNotification();

        Notification notification;

        // Notification par Email
        notification = fabrique.createNotification(
                FabriqueNotification.EMAIL
        );
        notification.envoyerNotification();

        // Notification par SMS
        notification = fabrique.createNotification(
                FabriqueNotification.SMS
        );
        notification.envoyerNotification();

        // Notification Push
        notification = fabrique.createNotification(
                FabriqueNotification.PUSH
        );
        notification.envoyerNotification();
    }
}