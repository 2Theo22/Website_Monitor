//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.updates;

import com.uas.project.notification.Notification;
import com.uas.project.observer.Observer;
import com.uas.project.user.User;

import java.util.ArrayList;
import java.util.List;

public class UpdateChecker {
    private static List<Observer> observers = new ArrayList<>();
    public static void getstamp(ArrayList<User> allusers){
        String url, oldstamp, newstamp, frequency;
        for(User user: allusers) {
            url = user.geturl();
            frequency = user.getfrequency();
            newstamp = "923"; //mock value
            oldstamp = "921"; //mock value
            checkforupdate(oldstamp, newstamp, url, user);
        }
    }

    public static void addobservation(Observer o) {
        observers.add(o);
    }

    public static void observernotification(String url, User user){
        for(Observer o : observers) {
            o.update(url, user);
        }
    }
     public static void checkforupdate(String oldstamp, String newstamp, String url, User user){
         if(!newstamp.equals(oldstamp)){
             oldstamp = newstamp;
             observernotification(url, user);
         }
     }
}
