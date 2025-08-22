package Oops;
interface Flyable{
    void fly();
}
class Bird implements Flyable{
    public void fly() {
        System.out.println("BIRDS FLY USING WINGS");
    }
}
class Aeroplane implements Flyable{
   public void fly() {
        System.out.println("AIRPLANE FLY USING ENGINE");
    }
}
public class InterfaceExample {
    public static void main(String[] args){
        Flyable A1 = new Bird();
        Flyable A2 = new Aeroplane();
        A1.fly();
        A2.fly();
    }
}
