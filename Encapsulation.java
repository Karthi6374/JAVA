package training;

public class Encapsulation {
    static void main(String[] args) {
        Bank_user user1=new Bank_user("SBI",50000,"Tara");
       // user1.displayUser();
        user1.setBalance(100000);
        user1.setName("Taraa");

        System.out.println(user1.bankname);
        System.out.println(user1.getBalance());
        System.out.println(user1.getName());


      //  System.out.println(user1 instanceof A1);

    }

}

class Bank_user{
    public String bankname;
    private String name;
    private int balance;

    Bank_user(String bankname,int balance,String accholder){
        this.balance=balance;
        this.bankname=bankname;
        this.name=accholder;
    }
    void displayUser(){
        System.out.println(bankname);

        System.out.println(name);
        System.out.println(balance);
    }

    String getName(){
        return name;
    }

    String setName(String newname){
        this.name=newname;
        return name;
    }

    int getBalance(){
        return balance;
    }

    int setBalance(int bal){
        this.balance=bal;
        return balance;
    }
}

class A1{

}
