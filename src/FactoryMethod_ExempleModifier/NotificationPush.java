package FactoryMethod_ExempleModifier;

public class NotificationPush extends Notification {

    @Override
    public void envoyerNotification() {
        System.out.println("Envoi d'une notification Push");
    }
}