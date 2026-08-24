package BasicsIO;

public class Email {
    static void main(String[] args) {
        User login1 = new User();
        User login2= new User("Vedant");
        User login3 = new User("Siddhi","Sid@123.com");
        User login4= new User("hj","hj@aol.com","1@kas");
        User login5 = new User("vdas", "null", "23218Ekasdg" );
        User[] logins ={login1,login2,login3,login4,login5};
        for(User login:logins){
            login.print();
        }
    }
}
