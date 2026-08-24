package Interfaces;

public class Fish implements Prey,Predator{
    @Override
    public void run(){
        System.out.println("Fish safely swim away");
    }
    @Override
    public void hunt(){
        System.out.println("Fish gets it food ");
    }
}
