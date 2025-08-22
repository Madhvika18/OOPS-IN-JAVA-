class Car{
    String brand;
    String model;
    double price;
    Car(String brand , String model, double price){
        this.brand = brand;
        this.model= model;
        this.price= price;
    }
    void display(){
        System.out.println("The brand name: "+ brand);
        System.out.println("The model: "+ model);
        System.out.println("The price: "+ price);
    }
}
public class classExample {
    public static void main(String[] args){
        Car C1 = new Car("Toyata","Fortuner",4000000);
        Car C2 = new Car("BMW", "M5",500000);
        C1.display();
        C2.display();
    }
}
