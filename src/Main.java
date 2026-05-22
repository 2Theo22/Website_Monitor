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
        //interface that will take in the input of the user
        while(true){
            System.out.println("\n--- Main Menu ---\n1.Add new subscription\n2.Change Notification Preference\n3.Change Notification Frequency\n4.Cancel Subsciption\n5.Exit\nEnter: ");
            int choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    User newuser = Registration.createUser(allusers);
                    allusers.add(newuser);

                case 2:
                    settings.notificationpreference(user1);
                    break;

                case 3:
                    settings.frequencypreference(user1);
                    break;

                case 4:
                    settings.deletesubscription(user1);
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
