package Oops;
class Calculator{
    void add(int a, int b){
        System.out.println(a +"+"+b +"=" + a+b);
    }
    void add(double a, double b){
        System.out.println(a +"+"+b+ "=" + (a+b));
    }
    void add(int a, int b, int c){
        System.out.println(a +"+"+b +"+" +c+"=" + a+b+c);
    }
}
public class OverloadExample {
    public static void main(String[] args){
        Calculator ob = new Calculator();
        ob.add(478,811);
        Calculator ob2 = new Calculator();
        ob2.add(563.09,872.34);
        Calculator ob3 = new Calculator();
        ob3.add(2374, 4639,8720);
    }
}
