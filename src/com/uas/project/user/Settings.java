package com.uas.project.user;

import java.util.List;

public class Settings {
    public static void notificationPreference(User user){
        String mail = "NA";
        String phone = "NA";
        System.out.println("Phone is currently set to: " +user.getPhone());
        System.out.println("Mail is currently set to: " +user.getMail());
        System.out.println("---Change Notification Preference---");
        System.out.println("Notification Options\n1.Phone\n2.Mail\n3.Both");
        int selection = ConsoleInput.readInt("Enter option: ");
        switch(selection){
            case 1:
                phone = ConsoleInput.readLine("Enter Phone-Number: ");
                break;
            case 2:
                mail = ConsoleInput.readLine("Enter Mail: ");
                break;
            case 3:
                phone = ConsoleInput.readLine("Enter Phone-Number: ");
                mail = ConsoleInput.readLine("Enter Mail: ");
                break;
            default:
                System.out.println("Error: Invalid input");
                return;
        }
        user.setPhone(phone);
        user.setMail(mail);
        System.out.println("Phone changed to: "+ user.getPhone());
        System.out.println("Mail changed to: " + user.getMail());
    }

    public static void frequencyPreference(User user){
        System.out.println("Notification frequency is currently set to: " +user.getFrequency());
        int frequency = ConsoleInput.readFrequency("Enter new frequency (in seconds, min 5): ");
        user.setFrequency(frequency);
        System.out.println("New frequency set to: " + user.getFrequency());
    }
    public static void deleteSubscription(List<User> allUsers, User user){
        allUsers.remove(user);
        System.out.println("Subscription cancelled");
    }
}
