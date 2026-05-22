package task;

public class firstandlastint {
    static void main(String[] args) {
          int n=12345;
          int last =n%10;
          int rest =n/10;
          int dig=(int)Math.log10(rest)+1;
          int result=last*(int)Math.pow(10,dig)+rest;
          System.out.println(result);
    }
}
