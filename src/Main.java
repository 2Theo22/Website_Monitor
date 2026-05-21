import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args){
        ArrayList<User> userList =  new ArrayList<User>();
        while (true){
            System.out.println("Enter option:\n1. New Subscription \n2. Edit Notification preference\n3. Edit frequency\n4. Delete Subscription\n5. Exit\nEnter option (1/2/3/4): ");
            int option = input.nextInt();
            input.nextLine();

            switch(option){
                case 1:
                    System.out.print("---New Subscription Selected");
                    Registration registration = new Registration();
                    User newUser = registration.createUser();
                    userList.add(newUser);
                    break;
                case 2:
                    String currentuser = userList.get(0);
                    String currentphone = currentuser.getPhone();
                    System.out.print("Option 2 works");
                    break;
                case 3:
                    System.out.print("Option 3 works");
                    break;
                case 4:
                    System.out.print("Option 4 works");
                case 5:
                    System.out.print("Closing program....");
                    return;
                default:
                    System.out.print("Invalid input");
            }
        }
    }
}


//sources used
// https://www.w3schools.com/java/java_arraylist.asp