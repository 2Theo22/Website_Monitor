package com.uas.project.main;

import com.uas.project.notification.Notification;
import com.uas.project.strategy.ComparisonStrategy;
import com.uas.project.strategy.HTMLContentStrategy;
import com.uas.project.strategy.SizeComparisonStrategy;
import com.uas.project.strategy.TextComparisonStrategy;
import com.uas.project.updates.UpdateChecker;
import com.uas.project.user.ConsoleInput;
import com.uas.project.user.Registration;
import com.uas.project.user.Settings;
import com.uas.project.user.User;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<User> allUsers = new ArrayList<User>();
        //3 test users (set a real mail/phone with menu entry 2 to receive real notifications)
        allUsers.add(new User("NA", "fakemail.com", "https://example.com", 60, 1));
        allUsers.add(new User("110", "NA", "https://example.com", 120, 2));
        allUsers.add(new User("110", "fakemail.com", "https://example.com", 360, 3));
        System.out.println(allUsers);

        UpdateChecker checker = new UpdateChecker();
        checker.setStrategy(new SizeComparisonStrategy());
        checker.addobservation(new Notification());
        for(User user : allUsers){
            checker.start(user);   //every user is checked in his own interval
        }

        while(true){
            System.out.println("\n--- Main Menu ---\n1.Add new subscription\n2.Change Notification Preference\n3.Change Notification Frequency\n4.Cancel Subscription\n5.Check for Updates now\n6.Change comparison strategy (current: " + checker.getStrategy().getName() + ")\n7.Exit");
            int choice = ConsoleInput.readInt("Enter: ");

            switch(choice){
                case 1:
                    User newUser = Registration.createUser(allUsers);
                    if(newUser != null){
                        allUsers.add(newUser);
                        checker.start(newUser);
                    }
                    break;
                case 2:
                    User u2 = selectUser(allUsers);
                    if(u2 != null){
                        Settings.notificationPreference(u2);
                    }
                    break;
                case 3:
                    User u3 = selectUser(allUsers);
                    if(u3 != null){
                        Settings.frequencyPreference(u3);
                        checker.reschedule(u3);
                    }
                    break;
                case 4:
                    User u4 = selectUser(allUsers);
                    if(u4 != null){
                        checker.stop(u4);
                        Settings.deleteSubscription(allUsers, u4);
                    }
                    break;
                case 5:
                    checker.getstamp(allUsers);
                    break;
                case 6:
                    changeStrategy(checker);
                    break;
                case 7:
                    checker.shutdown();
                    return;
                default:
                    System.out.println("Error: Invalid input");
            }
        }
    }

    private static User selectUser(ArrayList<User> allUsers){
        if(allUsers.isEmpty()){
            System.out.println("No subscriptions available");
            return null;
        }
        System.out.println("---Select Subscription---");
        for(int i = 0; i < allUsers.size(); i++){
            System.out.println(i + ": " + allUsers.get(i));
        }
        int selected = ConsoleInput.readInt("Select user (0 - " + (allUsers.size() - 1) + "): ");
        if(selected < 0 || selected >= allUsers.size()){
            System.out.println("Error: Invalid input");
            return null;
        }
        return allUsers.get(selected);
    }

    private static void changeStrategy(UpdateChecker checker){
        System.out.println("1.Size of page\n2.HTML source (hash)\n3.Visible text only");
        int s = ConsoleInput.readInt("Enter: ");
        ComparisonStrategy strategy;
        switch(s){
            case 1: strategy = new SizeComparisonStrategy(); break;
            case 2: strategy = new HTMLContentStrategy(); break;
            case 3: strategy = new TextComparisonStrategy(); break;
            default:
                System.out.println("Error: Invalid input");
                return;
        }
        checker.setStrategy(strategy);
        System.out.println("Strategy changed to: " + strategy.getName() + " (pages are re-checked as baseline at the next interval)");
    }
}
