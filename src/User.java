//The User class handles the User settings

import java.util.Scanner;

public class User {
    static Scanner input = new Scanner(System.in);
    private String mail;
    private String phone;
    private String frequency;

    public User(String mail, String phone, String frequency, String Url) {
        this.mail = mail;
        this.phone = phone;
        this.frequency = frequency;
    }

}

