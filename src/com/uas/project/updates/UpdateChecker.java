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
    private static ComparisonStragegy strategy;
    @Override
    public static void getstamp(ArrayList<User> allusers) {
        for (User user : allusers) {
            url = user.getUrl();
            String lastValue = strategy.getLastValue(url);
            boolean hasUpdate = strategy.checkForUpdate(url, lastValue);

            if(hasUpdate){
                observerNotification(url, user);
            }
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
}
