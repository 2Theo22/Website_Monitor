//Von: Theodor Adam
//SWE-D SS2026 Sheet 4,5 & 6

package com.uas.project.updates;

import com.uas.project.notification.Notification;
import com.uas.project.strategy.ComparisonStrategy;
import com.uas.project.observer.Observer;
import com.uas.project.user.User;

import java.util.ArrayList;
import java.util.List;

public class UpdateChecker {
    private  List<Observer> observers = new ArrayList<>();
    private ComparisonStrategy strategy;

    public  void getstamp(ArrayList<User> allusers) {
        for (User user : allusers) {
            String url = user.getUrl();
            String lastValue = strategy.getLastValue(url);
            boolean hasUpdate = strategy.checkForUpdate(url, lastValue);

            if(hasUpdate){
                observerNotification(url, user);
            }
        }
    }
    public void setStrategy(ComparisonStrategy strategy){
        this.strategy = strategy;
    }
    public void addobservation(Observer o) {
        observers.add(o);
    }

    public void observerNotification(String url, User user){
        for(Observer o : observers) {
            o.update(url, user);
        }
    }
}
