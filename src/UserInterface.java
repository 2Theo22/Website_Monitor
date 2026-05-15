import java.util.Scanner;

//das Interface, hier nur terminal based
public class UserInterface {
    Scanner input = new Scanner(System.in);
    Controller controller = new Controller();
    //Takes the user input for registration
    public void registrationinput(){
        System.out.print("Mail: ");
        String mail = input.nextLine();
        System.out.print("Phone: ");
        String phone = input.nextLine();
        System.out.print("password: ");
        String password = input.nextLine();
        controller.registration(mail, phone, password);
    }
}
