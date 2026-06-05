//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5
package com.uas.project.main;

import com.uas.project.notification.Notification;
import com.uas.project.updates.UpdateChecker;
import com.uas.project.user.Registration;
import com.uas.project.user.User;
import com.uas.project.user.Settings;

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
        ArrayList<User> allusers = new ArrayList<User>();
        allusers.add(user1);
        allusers.add(user2);
        allusers.add(user3);
        System.out.println(allusers);
        UpdateChecker.addobservation(new Notification());
        User currentuser = allusers.get(0); //default set to user1, cause else java complains
        //interface that will take in the user input
        while(true){
            System.out.println("\n--- Main Menu ---\n1.Add new subscription\n2.Change Notification Preference\n3.Change Notification Frequency\n4.Cancel Subsciption\n5.Exit\nEnter: ");
            int choice = input.nextInt();
            input.nextLine();

            if(choice > 1 && choice <= 4){
                System.out.println("---Select Subscription---");
                for(int i = 0; i < allusers.size(); i++){
                    System.out.println(i + ":" + allusers.get(i));
                }
                System.out.println("Select user (0 - " + allusers.size() + "):");
                int selectuser = input.nextInt();
                input.nextLine();
                if(selectuser <= allusers.size() && selectuser >= 0) {
                    currentuser = allusers.get(selectuser);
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
                    User newuser = Registration.createUser(allusers);
                    allusers.add(newuser);
                    break;
                case 2:
                    Settings.notificationpreference(currentuser);
                    break;

                case 3:
                    Settings.frequencypreference(currentuser);
                    break;

                case 4:
                    Settings.deletesubscription(currentuser);
                    break;

                case 5:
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
