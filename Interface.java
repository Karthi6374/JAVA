package training;

public class Interface {
    static void main(String[] args) {

        DisplayUser obj=new DisplayUser();
        System.out.println(obj.displayUser("Tom"));
        System.out.println(obj.balance());
        obj.deposit(20000);
        System.out.println(obj.balance());
        System.out.println(DisplayUser.bankname);

        DisplayUser obj2=new DisplayUser();
        System.out.println(obj2.displayUser("Jerry"));
        System.out.println(obj2.balance());
        obj2.deposit(40000);
        System.out.println(obj2.balance());
        System.out.println(DisplayUser.bankname);
    }
}

interface IBank{
     int balance();
    void pin();

}

abstract class Cash{
    abstract int deposit(int amt);
    void withdraw(){
        System.out.println("Amount withdrawn");
    }
}

class DisplayUser extends  Cash implements IBank{
    static String bankname="SBI";
    int balance=50000;
    String username;
    @Override
    int deposit(int amt){
        balance+=amt;
        //System.out.println(balance);
        return balance;
    }

    String displayUser(String username){
        //System.out.println(username);
        return username;

    }

    @Override
    public int balance() {
       // System.out.println(balance);
        return balance;
    }

    @Override
    public void pin() {
        System.out.println("Show pin...");
    }
}
