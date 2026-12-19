//this class will generate a notification message and then call the class that will send the notification
package com.uas.project.notification;
import com.uas.project.observer.Observer;
import com.uas.project.user.User;

public class Notification implements Observer {
    @Override
    public void update(String url, User user){
        String notification = "new update at: " + url;
        String phone = user.getPhone();
        String mail = user.getMail();
        if(!mail.equals("NA")){
            MailNotificator.sendNotification(mail, notification);
        }
        if(!phone.equals("NA")){
            PhoneNotificator.sendNotification(phone, notification);
        }
    }
}

