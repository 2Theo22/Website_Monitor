import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String phone, mail;
        int frequency;
        Scanner input = new Scanner(System.in);
        //creating 3 test objects, for testing the other classes
        User user1 = new User("NA", "fakemail.com", "google.com", 60);
        User user2 = new User("110", "NA", "google.com", 120);
        User user3 = new User("110", "fakemail.com", "google.com", 360);

        //interface that will take in the input of the user
        while(true){
            System.out.println("\n--- Main Menu ---\n1.Change Notification Preference\n2.Change Notification Frequency\n3.Cancel Subsciption\n4.Exit\nEnter: ");
            int choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    settings.notificationpreference(user1);
                    break;

                case 2:
                    settings.frequencypreference(user1);
                    break;

                case 3:
                    settings.deletesubscription(user1);
                    break;

                case 4:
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