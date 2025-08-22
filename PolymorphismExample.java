package Oops;
class Employee{
    void work(){
        System.out.println("EMPLYOEE WORKS...");
    }
}
class Manager extends Employee{
    void work(){
        System.out.println("MANAGER IS MANAGIING TEAM....");
    }
}
public class PolymorphismExample {
    public static void main(String[] args){
        Employee Parvesh = new Manager();
        Parvesh.work();
    }
}
