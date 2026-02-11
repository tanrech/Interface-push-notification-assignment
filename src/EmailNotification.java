public class EmailNotification implements NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("sending Email notification:" +message);
    }
}
