public class PushNotification implements NotificationService{
   private String devicedId;
   public PushNotification(String devicedId){
       this.devicedId=devicedId;
   }

    @Override
   public void sendNotification(String devicedId){

        System.out.println("Sending Push Notification to Device ["
                + devicedId + "]: " );
    }
      @Override
    public void setDefaultPriority(String priority) {
        System.out.println("Push Notification Priority set to: " + priority);
    }
}
