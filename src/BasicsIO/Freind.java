package BasicsIO;

public class Freind {
    String name;
    int age;
    static int noOfFriends;
    Freind(String name,int age){
        this.name=name;
        this.age=age;
        noOfFriends++;
    }
    Freind(){
        this.name ="null";
        this.age = 0;
        noOfFriends++;
    }
    void print(){
        System.out.println("Name: "+name + "Age: "+age);
    }

}
