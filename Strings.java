package training;

import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {
        String s="Hello Java program language!!!  ";
        System.out.println(s);
        System.out.println(s.length());
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.trim());
        System.out.println(s.charAt(10));
        System.out.println(s.codePointAt(10));
        System.out.println(s.concat(" language"));
        System.out.println(s.contains("z"));
        System.out.println(s.indexOf("a"));
        System.out.println(s.lastIndexOf("a"));
        String s1="Hello";
        System.out.println(s1.isBlank());
        System.out.println(s1.isEmpty());
        System.out.println(s1.equals("Hello"));


        int a=3;
        int b=3;
        System.out.println(a==b);
       // System.out.println(a.equals(b));    //cant use equals in integer type

        String s3=new String("HELLO");
        String s4=new String("HAll ");
        System.out.println(s3.equals(s4));
        System.out.println(s3==s4);

        System.out.println(s3.contentEquals(s4));
        System.out.println(s3.equalsIgnoreCase(s4));
        System.out.println(s3.endsWith(" o ".trim()));
        System.out.println(s3.startsWith("h".toUpperCase()));
        char[] characterArray=s3.toCharArray();
        System.out.println(characterArray);
        System.out.println(Arrays.toString(characterArray));
        for(char c: characterArray){
            System.out.print(c+"-");
        }
        System.out.println();
        System.out.println(characterArray[0]);
        System.out.println(s3.codePointBefore(3));
        String s5=s3.replace("H","HH");
        System.out.println(s5);
        System.out.println(s3.compareTo(s4));
//        System.out.println(s3.replaceFirst());

        System.out.println(s.substring(3,8));
        var arr=s.split(" ");
        System.out.println(arr);
        System.out.println("Type is "+arr.getClass().getSimpleName());

        for(var x: arr){
            System.out.print(x+" ");
        }

        System.out.println();
        System.out.println("String is ...");
        String s2=String.join(" ", arr);
        System.out.println(s2);
        System.out.println("Type is:"+s2.getClass().getSimpleName());










    }
}
