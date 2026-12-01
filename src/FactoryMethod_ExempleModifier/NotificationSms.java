package FactoryMethod_ExempleModifier;

public class NotificationSms extends Notification {

    @Override
    public void envoyerNotification() {
        System.out.println("Envoi d'une notification par SMS");
    }
}