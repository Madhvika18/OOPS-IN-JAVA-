package Oops;
class Engine{
    void start(){
        System.out.println("ENGINE STARTED....");
    }
}
class Car{
    Engine engine = new Engine();
    void drive(){
        System.out.println("Car WILL BE STARTED SOON");
        engine.start();
        System.out.println("CAR STARTED");
    }
}
public class Hasaex {
    public static void main(String[] args){
        Car C1 = new Car();
        C1.drive();
    }
}



