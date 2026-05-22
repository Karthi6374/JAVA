package training;

public class Typecasting {
    public static void main(String[] args) {
        int a=90;
        double b=a;                 //auto boxing
        System.out.println(b);

        double c=45.8;
        int d=(int)c;
        System.out.println(d);//unboxing

        String s="123";
        System.out.println(s.getClass().getSimpleName());
        int a1=Integer.parseInt(s);
        Integer a2=(Integer) a1;
        System.out.println(a2);
        System.out.println(a2.getClass().getSimpleName());

        Long a3=(Long)Long.parseLong(s);
        System.out.println(a3.getClass().getSimpleName());

int x=89;
        String s1=String.valueOf(x);
        System.out.println(s1);
        System.out.println(s1.getClass());

        char ch='a';
        int ch1=ch;
        System.out.println(ch1);

        int b1=66;
        char ch2=(char)b1;
        System.out.println(ch2);

        Character ch3=ch2;
        System.out.println(ch3.getClass());


    }
}
