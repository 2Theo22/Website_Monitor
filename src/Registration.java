import java.util.Scanner;



//The task of this class is to take in the needed user input and the creates a User object out of it
public class Registration {
    static Scanner input = new Scanner(System.in);

    public int subscriptiontype() {
        int subtype;
        System.out.println("---Creating New Subscription---");
        while (true) {
            System.out.println("Enter subscription type\n1. Phone\n2. Mail\n3. Both");
            subtype = input.nextInt();
            input.nextLine();
            if (subtype == 1 || subtype == 2 || subtype == 3) {
                return subtype;
            } else {
                System.out.println("Invalid input");
            }
        }

    }

    public User userinput(int subtype){
        String mail = "NA";
        String phone = "NA";
        String url, password;
        System.out.println("---Enter your information---");
        switch(subtype){
            case 1:
                System.out.println("Enter Mail");
                mail = input.nextLine();
                break;
            case 2:
                System.out.println("Enter Phone");
                phone = input.nextLine();
                break;

            default:
                System.out.println("Enter Mail");
                mail = input.nextLine();
                System.out.println("Enter Phone");
                phone = input.nextLine();
                break;
        }
        System.out.println("Enter Url:");
        url = input.nextLine();
        System.out.println("Enter password");
        password = input.nextLine();
        return new User(mail, phone, url, password);
    }
}


