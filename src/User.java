//The User class handles the User settings

public class User {
    private String phone, mail, url;
    private int frequency;

    //Contructor
    User(String phone, String mail, String url, int frequency){
        this.phone = phone;
        this.mail = mail;
        this.url = url;
        this.frequency = frequency;
    }

    //getter -> to read
    String getPhone(){
        return this.phone;
    }
    String getMail(){
        return this.mail;
    }
    String geturl(){
        return this.url;
    }
    String getfrequency(){
        return this.frequency + "s";
    }

    //setters -> to write
    void setPhone(String phone){
        this.phone = phone;
    }

    void setMail(String mail){
        this.mail = mail;
    }

    void setFrequency(int frequency){
        this.frequency = frequency;
    }

}


// Sources used for creating this class
// https://www.youtube.com/watch?v=ZD7CB6wKg8A
// https://www.youtube.com/watch?v=OjrR_C_UPjc


// Sources used as help for this class
// https://www.youtube.com/watch?v=pgBk8HC7jbU