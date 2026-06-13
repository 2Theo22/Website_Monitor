//Von: Theodor Adam
//SWE-D SS2026 Sheet 4,5 & 6
package com.uas.project.main;

import com.uas.project.notification.Notification;
import com.uas.project.updates.UpdateChecker;
import com.uas.project.user.Registration;
import com.uas.project.user.User;
import com.uas.project.user.Settings;
import com.uas.project.strategy.SizeComparisonStrategy;


import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        String phone, mail;
        int frequency, id;
        Scanner input = new Scanner(System.in);
        //creating 3 test objects, for testing the other classes
        User user1 = new User("NA", "fakemail.com", "google.com", 60, 1);
        User user2 = new User("110", "NA", "google.com", 120,2);
        User user3 = new User("110", "fakemail.com", "google.com", 360, 3);
        ArrayList<User> allUsers = new ArrayList<User>();
        allUsers.add(user1);
        allUsers.add(user2);
        allUsers.add(user3);
        System.out.println(allUsers);

        User currentUser = allUsers.get(0); //default set to user1, cause else java complains
        //Strategy wird hier erstellt
        UpdateChecker checker = new UpdateChecker();
        checker.setStrategy(new SizeComparisonStrategy());
        checker.addobservation(new Notification());
        //interface that will take in the user input
        while(true){
            System.out.println("\n--- Main Menu ---\n1.Add new subscription\n2.Change Notification Preference\n3.Change Notification Frequency\n4.Cancel Subsciption\n5. Check for Updates\n6.Exit\nEnter: ");
            int choice = input.nextInt();
            input.nextLine();

            if(choice > 1 && choice <= 4){
                System.out.println("---Select Subscription---");
                for(int i = 0; i < allUsers.size(); i++){
                    System.out.println(i + ":" + allUsers.get(i));
                }
                System.out.println("Select user (0 - " + allUsers.size() + "):");
                int selectUser = input.nextInt();
                input.nextLine();
                if(selectUser <= allUsers.size() && selectUser >= 0) {
                    currentUser = allUsers.get(selectUser);
                }
                else{
                    System.out.println("Error: Invalid input");
                }
            }
            else if (choice > 5 || choice < 1) {
                System.out.println("Error: Invalid input");
            }

            switch(choice){
                case 1:
                    User newUser = Registration.createUser(allUsers);
                    allUsers.add(newUser);
                    break;
                case 2:
                    Settings.notificationPreference(currentUser);
                    break;

                case 3:
                    Settings.frequencyPreference(currentUser);
                    break;

                case 4:
                    Settings.deleteSubscription(currentUser);
                    break;
                case 5:
                    checker.getstamp(allUsers);
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid input");
            }

        }
    }
}

//Reference Sources
// https://www.w3schools.com/java/java_user_input.asp
// https://www.w3schools.com/java/java_arraylist.asp
