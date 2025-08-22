package shekhar;
import java.util.Scanner;
public class persentage {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the marks of student:");
        System.out.println("English: ");
        float English = scan.nextFloat();
        System.out.println("physice : ");
        float physice = scan.nextFloat();
        System.out.println("Hindi:");
        float Hindi = scan.nextFloat();
        System.out.println("chemistry: ");
        float chemistry = scan.nextFloat();
        System.out.println("Math:");
        float Math = scan.nextFloat();
        System.out.println("total marks:");
        float total = (English+Hindi+physice+chemistry+Math)/500*100;
        System.out.println(total);
    }

}
