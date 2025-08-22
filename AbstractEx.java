package Oops;
abstract class Shape{
    abstract void area();
}
class Circle extends Shape{
    double r;
    Circle(double r){
        this.r= r;
    }
    void area(){
        double result = Math.PI*r*r;
        System.out.println("Area of Circle :" + result);
    }
}
class Rectangle extends Shape{
    double l ,b;
    Rectangle(double l, double b){
        this.l= l;
        this.b = b;
    }
    void area(){
        double result = l*b;
        System.out.println("Area of Rectangle :" + result);
    }
}
public class AbstractEx {
    public static void main(String[] args){
        Shape s1 = new Circle(7.0);
        s1.area();
        Shape s2 = new Rectangle(35, 87);
        s2.area();
    }
}
