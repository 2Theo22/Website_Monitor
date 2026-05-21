//The User class handles the User settings

import java.util.Scanner;

public class User {
    static Scanner input = new Scanner(System.in);
    private String mail;
    private String phone;
    private String frequency;
    private String url;

    public User(String mail, String phone, String url, String frequency) {
        this.mail = mail;
        this.phone = phone;
        this.frequency = frequency;
        this.url = url;
    }



    public void editNotificationPreference(String mail, String phone){
        System.out.println("---Changing Notification Preference---");

        System.out.println("Select notification preference\n1. Mail\n2. Phone \n3. Both\nEnter: ");
        int choice = input.nextInt();
        input.nextLine();
        phone = "NA";
        mail = "NA";
        switch(choice){
            case 1:
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
            case 2:
                System.out.println("Enter phone: ");
                phone = input.nextLine();
            case 3:
                System.out.println("Enter Mail: ");
                mail = input.nextLine();
                System.out.println("Enter phone: ");
                phone = input.nextLine();


        }
    }

}

