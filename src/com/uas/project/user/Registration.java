//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.user;

import java.util.List;
import java.util.Scanner;


//This class lets user add a new subscription
public class Registration {

    public static User createUser(List<User> allusers){
        Scanner input = new Scanner(System.in);
        int id, frequency;
        String mail = "NA";
        String phone = "NA";
        String url;
        System.out.println("---Add New Subscription---");
        System.out.println("Select Subscription Type\n1.Mail\n2.Phone\n3.Both\nEnter:");
        int choice = input.nextInt();
        input.nextLine();
        switch(choice){
            case 1:
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
                break;
            case 2:
                System.out.println("Enter Phone Number: ");
                phone = input.nextLine();
                break;
            case 3:
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
                System.out.println("Enter Phone Number: ");
                phone = input.nextLine();
                break;
            default:
                System.out.println("Error: Invalid Input");
        }
        System.out.println("Enter Url: ");
        url = input.nextLine();
        System.out.println("Enter Frequency (in seconds): ");
        frequency = input.nextInt();
        input.nextLine();
        id = allusers.size()+1;

        return new User(phone, mail, url, frequency, id);

    }
}
