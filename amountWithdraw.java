package ExceptionHandling;

class LowbalanceException extends RuntimeException{
    public LowbalanceException(String message){
        super(message);
    }
}
 class AmountWithdraw {
    private int balance;

    public AmountWithdraw(int balance){
        this.balance=balance;
    }
    public void withdraw(int amount){
        if (amount>balance){
            throw new LowbalanceException("insufficient balance!");
        }
        balance-=amount;
        System.out.println("withdraw sucessfully.Remaining balance"+balance);
    }
}
    class Main{
    public static void main(String[] args) {
        AmountWithdraw acc=new AmountWithdraw(1000);

        acc.withdraw(500);
        acc.withdraw(700);
    }
}
