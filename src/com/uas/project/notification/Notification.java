//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

//this class will generate a notification message and then call the class that will send the notification

package com.uas.project.notification;
import com.uas.project.observer.Observer;
import com.uas.project.user.User;

public class Notification implements Observer {
    @Override
    public void update(String url, User user){
        String notification, phone, mail;
        phone = user.getPhone();
        mail = user.getMail();
        url = user.geturl();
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
