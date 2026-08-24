package BasicsIO;

public class User {
    String Username;
    String Email;
    String Password;
    User(){
        this.Username = "Guest";
        this.Email = "null";
        this.Password = "null";
    }
    User(String username, String email, String password){
        this.Username = username;
        this.Email = email;
        this.Password = password;
    }
    User(String username, String email){
        this.Username = username;
        this.Email = email;
    }
    User(String username){
        this.Username = username;
    }

    void print(){
        System.out.println(this.Username+" "+this.Email+" "+this.Password);
    }

}
