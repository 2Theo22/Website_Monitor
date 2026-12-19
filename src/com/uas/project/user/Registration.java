package com.uas.project.user;

import java.util.List;


public class Registration {

    public static User createUser(List<User> allusers){
        String mail = "NA";
        String phone = "NA";
        System.out.println("---Add New Subscription---");
        System.out.println("Select Subscription Type\n1.Mail\n2.Phone\n3.Both");
        int choice = ConsoleInput.readInt("Enter: ");
        switch(choice){
            case 1:
                mail = ConsoleInput.readLine("Enter Mail: ");
                break;
            case 2:
                phone = ConsoleInput.readLine("Enter Phone Number (+49...): ");
                break;
            case 3:
                mail = ConsoleInput.readLine("Enter Mail: ");
                phone = ConsoleInput.readLine("Enter Phone Number (+49...): ");
                break;
            default:
                System.out.println("Error: Invalid Input");
                return null;
        }
        String url = ConsoleInput.readLine("Enter Url: ");
        if(!url.matches("(?i)^https?://.*")){
            url = "https://" + url;
        }
        int frequency = ConsoleInput.readFrequency("Enter Frequency (in seconds, min 5): ");

        int id = 1;
        for(User u : allusers){
            id = Math.max(id, u.getId() + 1);
        }
        return new User(phone, mail, url, frequency, id);
    }
}
