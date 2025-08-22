//Encapsulation
package Oops;
class Bank{
    private String Accno;
    private double Balance;
    public void setacc(String accnumber){
        Accno = accnumber;
    }
    public String getacc(){
        return Accno;
    }
    public void setbal(double bal){
        if(bal>=0) {
            Balance = bal;
        }
        else
            System.out.println("Balance cannot be negative");
    }
    public double getbal(){
        return Balance;
    }
}
public class EnsEx {
    public static void main(String[] args){
        Bank acc1 = new Bank();
        Bank acc2 = new Bank();
        acc1.setacc("AC1187");
        acc1.setbal(39800);
        System.out.println("Account number:" + acc1.getacc());
        System.out.println("Account balance:" + acc1.getbal());
        acc2.setacc("AC3240");
        acc1.setbal(-200);
        System.out.println("Account number:" + acc2.getacc());
        System.out.println("Account balance:" + acc2.getbal());
    }
}
