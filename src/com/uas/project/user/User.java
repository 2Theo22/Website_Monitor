package com.uas.project.user;

public class User {
    private volatile String phone, mail;
    private final String url;
    private volatile int frequency;
    private int id;

    public User(String phone, String mail, String url, int frequency, int id){
        this.phone = phone;
        this.mail = mail;
        this.url = url;
        this.frequency = frequency;
        this.id = id;
    }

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
    public int getFrequencySeconds(){
        return this.frequency;
    }
    public int getId(){return this.id;}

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

    @Override
    public String toString(){
        return "User " + id + " [url=" + url + ", mail=" + mail + ", phone=" + phone + ", every " + frequency + "s]";
    }
}
