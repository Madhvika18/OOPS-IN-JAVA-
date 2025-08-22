package Oops;
class Animal{
    void sound(){
        System.out.println("Animals make sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks ");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("Cat meows ");
    }
}
public class inheritEx {
public static void main(String[] args){
    //polymorphism :Base class reference pointing to derived class objects
    Animal a1 = new Dog(); //upcasting
    Animal a2 =new Cat(); //upcasting
    a1.sound();
    a2.sound();
}
}

