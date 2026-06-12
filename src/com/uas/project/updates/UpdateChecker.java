//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.updates;

import com.uas.project.notification.Notification;
import com.uas.project.observer.Observer;
import com.uas.project.user.User;

import java.util.ArrayList;
import java.util.List;

public class UpdateChecker implements ComparisonStrategy {
    private static List<Observer> observers = new ArrayList<>();
    @Override
    public static void getstamp(ArrayList<User> allusers){
        String url, oldstamp, newstamp, frequency;
        for(User user: allusers) {
            url = user.geturl();
            frequency = user.getfrequency();
            newStamp = "923"; //mock value
            oldStamp = "921"; //mock value
            checkforupdate(oldStamp, newStamp, url, user);
        }
    }

    public static void addobservation(Observer o) {
        observers.add(o);
    }

    public static void observerNotification(String url, User user){
        for(Observer o : observers) {
            o.update(url, user);
        }
    }

    //this in new class
     public static void checkForUpdate(String oldStamp, String newStamp, String url, User user){
         if(!newStamp.equals(oldStamp)){
             oldStamp = newStamp;
             observerNotification(url, user);
         }
     }
}
