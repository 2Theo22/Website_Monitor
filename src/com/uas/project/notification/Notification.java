//this class will generate a notification message and then call the class that will send the notification

package com.uas.project.notification;
import com.uas.project.user.User;

public class Notification {
   public static void notificationgeneration(User user1, String url){
       String notification, phone, mail;
       phone = user1.getPhone();
       mail = user1.getMail();
       url = user1.geturl();
         notification = "new update at: " + url;
         if(phone.equals("NA") && !mail.equals("NA")){
              MailNotificator.sendNotification(notification);
         }
         else if(mail.equals("NA") && !phone.equals("NA")){
             PhoneNotificator.sendNotification(notification);
         }
         else{
             MailNotificator.sendNotification(notification);
             PhoneNotificator.sendNotification(notification);
         }
    }
}
