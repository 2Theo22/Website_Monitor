
package com.uas.project.updates;

import com.uas.project.observer.Observer;
import com.uas.project.strategy.ComparisonStrategy;
import com.uas.project.user.User;

import java.util.List;
import java.util.Map;
import java.util.concurrent.*;


public class UpdateChecker {
    private final List<Observer> observers = new CopyOnWriteArrayList<>();
    private final Map<Integer, String> lastValues = new ConcurrentHashMap<>();
    private final Map<Integer, ScheduledFuture<?>> tasks = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(4, r -> {
        Thread t = new Thread(r, "update-checker");
        t.setDaemon(true);
        return t;
    });
    private volatile ComparisonStrategy strategy;

    public void setStrategy(ComparisonStrategy strategy){
        this.strategy = strategy;
        lastValues.clear();
    }
    public ComparisonStrategy getStrategy(){
        return strategy;
    }
    public void addobservation(Observer o) {
        observers.add(o);
    }


    public void start(User user){
        stop(user);
        ScheduledFuture<?> task = scheduler.scheduleWithFixedDelay(
                () -> check(user), 0, user.getFrequencySeconds(), TimeUnit.SECONDS);
        tasks.put(user.getId(), task);
    }

    public void stop(User user){
        ScheduledFuture<?> task = tasks.remove(user.getId());
        if(task != null){
            task.cancel(false);
        }
        lastValues.remove(user.getId());
    }


    public void reschedule(User user){
        start(user);
    }


    public void getstamp(List<User> allusers) {
        for (User user : allusers) {
            check(user);
        }
    }

    private void check(User user){
        synchronized (user) {
            String url = user.getUrl();
            try {
                String newValue = strategy.getValue(url);
                String oldValue = lastValues.put(user.getId(), newValue);
                if(oldValue == null){
                    System.out.println("[Checker] start watching " + url + " (user " + user.getId() + ")");
                } else if(strategy.hasChanged(oldValue, newValue)){
                    observerNotification(url, user);
                } else {
                    System.out.println("[Checker] no change at " + url + " (user " + user.getId() + ")");
                }
            } catch (Exception e) {

                System.out.println("[Checker] could not check " + url + ": " + e.getMessage());
            }
        }
    }

    public void observerNotification(String url, User user){
        for(Observer o : observers) {
            o.update(url, user);
        }
    }

    public void shutdown(){
        scheduler.shutdownNow();
    }
}
