//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5

package com.uas.project.user;

public class User {
    private String phone, mail, url;
    private int frequency, id;

    //Contructor
    public User(String phone, String mail, String url, int frequency, int id){
        this.phone = phone;
        this.mail = mail;
        this.url = url;
        this.frequency = frequency;
        this.id = id;
    }

    //getter -> to read
    public String getPhone(){
        return this.phone;
    }
    public String getMail(){
        return this.mail;
    }
    public String getUrl(){
        return this.url;
    }
    public String getFrequency(){
        return this.frequency + "s";
    }
    public int getId(){return this.id;}

    //setters -> to write
    public void setPhone(String phone){
        this.phone = phone;
    }

    public void setMail(String mail){
        this.mail = mail;
    }

    public void setFrequency(int frequency){
        this.frequency = frequency;
    }

    public void setId(int id){this.id = id;}
}


// Sources used for creating this class
// https://www.youtube.com/watch?v=ZD7CB6wKg8A
// https://www.youtube.com/watch?v=OjrR_C_UPjc