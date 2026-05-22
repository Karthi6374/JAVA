package ExceptionHandling;

public class array {
    static void main(String[] args) {
        int[]arr={1,2,3};


        try{
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException ex){
            System.out.println("ArrayIndexOutOfBoundsException");
        }
        catch (Exception ex){
            System.out.println("Genric exceptional handling");
        }

    }
}
