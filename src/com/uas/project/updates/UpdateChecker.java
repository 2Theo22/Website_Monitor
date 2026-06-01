package com.uas.project.updates;

import com.uas.project.notification.Notification;
import com.uas.project.user.User;

import java.util.ArrayList;

public class UpdateChecker {
    static void getstamp(ArrayList<User> allusers){
        String url, oldstamp, newstamp, frequency;
        for(User user: allusers) {
            url = user.geturl();
            frequency = user.getfrequency();
            newstamp = "923"; //mock value
            oldstamp = "921"; //mock value
            checkforupdate(oldstamp, newstamp, url, user);
        }
    }

     static void checkforupdate(String oldstamp, String newstamp, String url, User user){
         if(!newstamp.equals(oldstamp)){
             oldstamp = newstamp;
             Notification.notificationgeneration(user, url);
         }
     }
}
