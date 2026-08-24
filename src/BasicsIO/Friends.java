package BasicsIO;

public class Friends {
    static void main(String[] args) {


        Freind friends1 = new Freind();
        Freind friends2 = new Freind("V",21);
        Freind[] friends = {friends1, friends2};
        for (Freind f : friends) {
            f.print();
            System.out.println(Freind.noOfFriends);
        }
    }
}
