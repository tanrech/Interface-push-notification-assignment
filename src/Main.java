//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NotificationService email=new EmailNotification();
        email.sendNotification("Your account has been created.");
        System.out.println();

        NotificationService sms=new SMSNotification();
        sms.sendNotification("your OPTcode is 1234.");
        System.out.println();

        NotificationService push=new PushNotification("Device123");
        push.setDefaultPriority("High");
        push.sendNotification("You have new message");
        }

    }
