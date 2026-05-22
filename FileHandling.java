package training;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling {
    public static void main(String[] args) throws IOException {
        File f1=new File("D:\\FileHandling\\Dir1\\Dir2");
        f1.mkdir();
        f1.mkdirs();
        if(f1.createNewFile()){
            System.out.println("File created");
        }
        else{
            System.out.println("File already exists");
        }

        File f2=new File("D:\\FileHandling\\Dir1\\Dir2\\file1.txt");
        File f3=new File("D:\\FileHandling\\Dir1\\Dir2\\file2.doc");
        File f4=new File("D:\\FileHandling\\Dir1\\Dir2\\file3.pdf");
        File f5=new File("D:\\FileHandling\\Dir1\\Dir2\\file4.xlsx");
        f2.createNewFile();
        f3.createNewFile();
        f4.createNewFile();
        f5.createNewFile();

        FileWriter fw=new FileWriter("D:\\FileHandling\\Dir1\\Dir2\\file1.txt");
        fw.write("Hello Java\n");
        fw.write("Name:Karthik\n");
        fw.write("Place:Cbe\n");
        fw.write("Mobile:9087654321\n");
        fw.close();

        FileReader fr=new FileReader("D:\\FileHandling\\Dir1\\Dir2\\file1.txt");
        int a;
        while( (a=fr.read())!=-1){
            char b=(char)a;
            System.out.print(b);
        }
        fr.close();


    }

}
