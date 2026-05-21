import java.util.Scanner;

//This class will handle changes to the user via calling setter methods
public class settings {
    static Scanner input = new Scanner(System.in);

    //this function will change the notificationpreference and add the new reference
    static void notificationpreference(User user1){
        String mail = "NA";
        String phone = "NA";
        System.out.println("Phone is currently set to: " +user1.getPhone());
        System.out.println("Mail is currently set to: " +user1.getMail());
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
        user1.setPhone(phone);
        user1.setMail(mail);
        System.out.println("Phone changed to: "+ user1.getPhone() + "\n");
        System.out.println("Mail changed to: " + user1.getMail()+ "\n");
    }

    static void frequencypreference(User user1){
        int frequency;
        System.out.println("Notification frequency is currently set to: " +user1.getfrequency());
        System.out.println("Enter new frequency (in seconds): ");
        frequency = input.nextInt();
        input.nextLine();
        user1.setFrequency(frequency);
        System.out.println("New frequency set to: " + user1.getfrequency());
    }

    static void deletesubscription(User user1){
        user1 = null;
        System.out.println("Subscription cancelled");
    }
}
