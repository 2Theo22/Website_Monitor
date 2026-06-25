//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.user;

import java.util.Scanner;


public class Settings {
    static Scanner input = new Scanner(System.in);

    //this function will change the notificationpreference and add the new reference
    public static void notificationPreference(User user){
        String mail = "NA";
        String phone = "NA";
        System.out.println("Phone is currently set to: " +user.getPhone());
        System.out.println("Mail is currently set to: " +user.getMail());
        System.out.println("---Change Notification Preference---");
        System.out.println("Notification Options\n1.Phone\n2.Mail\n3.Both\nEnter option:");
        int selection = input.nextInt();
        input.nextLine();
        switch(selection){
            case 1:
                System.out.println("Enter Phone-Number: ");
                phone = input.nextLine();
                break;
            case 2:
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
                break;
            case 3:
                System.out.println("Enter Phone-Number: ");
                phone = input.nextLine();
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
                break;
            default:
                System.out.println("Error: Invalid input");
        }
        user.setPhone(phone);
        user.setMail(mail);
        System.out.println("Phone changed to: "+ user.getPhone() + "\n");
        System.out.println("Mail changed to: " + user.getMail()+ "\n");
    }

    public static void frequencyPreference(User user){
        int frequency;
        System.out.println("Notification frequency is currently set to: " +user.getFrequency());
        System.out.println("Enter new frequency (in seconds): ");
        frequency = input.nextInt();
        input.nextLine();
        user.setFrequency(frequency);
        System.out.println("New frequency set to: " + user.getfrequency());
    }

    public static void deleteSubscription(User user){
        user = null;
        System.out.println("Subscription cancelled");
    }
}
