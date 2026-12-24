package model;

public interface Notifiable {
    void sendNotification(String message);

    default String notificationChannel() {
        return "SMS";
    }
}
