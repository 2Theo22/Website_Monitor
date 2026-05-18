//The User class handles the User settings

import java.util.Scanner;

public class User {
    static Scanner input = new Scanner(System.in);
    private String mail;
    private String phone;
    private String password;
    public User(String mail, String phone, String password, String Url){
        this.mail = mail;
        this.phone = phone;
        this.password = password;
    }


    public boolean password_check(String password){
        System.out.println("---Login---");
        String passwordCheck;
        while(true){
            System.out.println("Enter Password: ");
            passwordCheck = input.nextLine();
            if(password.equals(passwordCheck)){
                return true;
            }
            else{
                System.out.println("Error, wrong Password");
            }
        }

    }
}
