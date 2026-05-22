package ExceptionHandling;

public class marks {
    static void checkMarks(int marks){
        if(marks<35){
            System.out.println("fail:mark is less than 35");
            throw new ArithmeticException("fail:mark less than 35");
        }
        else{
            System.out.println("pass");
        }
    }

     public static void main(String[] args) {
        try{
            checkMarks(30);
        }
        catch (ArithmeticException e){
            System.out.println("exception caught:"+ e.getMessage());
        }
    }
}
