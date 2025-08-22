package Oops;
class Student{
    String name;
    int Rollno;
    Student(String name,int Rollno){
        this.name= name;
        this.Rollno = Rollno;
    }
    void Display(){
        System.out.println("Name:" +name);
        System.out.println("Roll no:" +Rollno);
        System.out.println("_________________");
    }
}
public class ConsEx {
    public static void main(String[] args){
        Student s1= new Student("Madhvika", 101);
        Student s2= new Student("Parvesh", 102);
        s1.Display();
        s2.Display();
    }
}
