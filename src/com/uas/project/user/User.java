package com.uas.project.user;

public class User {
    private String phone, mail, url;
    private int frequency, id;

    //Contructor
    User(String phone, String mail, String url, int frequency, int id){
        this.phone = phone;
        this.mail = mail;
        this.url = url;
        this.frequency = frequency;
        this.id = id;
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
    int getId(){return this.id;}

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

    void setId(int id){this.id = id;}
}


// Sources used for creating this class
// https://www.youtube.com/watch?v=ZD7CB6wKg8A
// https://www.youtube.com/watch?v=OjrR_C_UPjc