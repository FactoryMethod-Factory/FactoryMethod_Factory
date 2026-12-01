package FactoryMethod_ExempleModifier;

public class NotificationEmail extends Notification {

    @Override
    public void envoyerNotification() {
        System.out.println("Envoi d'une notification par Email");
    }
}