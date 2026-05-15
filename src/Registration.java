
//Erstellt das neue User objekt
public class Registration {

    public User createUser(String mail, String phone, String password){
        return new User(mail, phone, password);
    }
}


