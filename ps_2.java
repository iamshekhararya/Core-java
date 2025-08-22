package shekhar;
import java.util.Scanner;
public class ps_2 {
    public static void main(String[]args){
        float a = 7/40.f*9/20.f;
        System.out.println(a);
        char grade = 'B';
        grade = (char)(grade+8);
        System.out.println(grade);
        grade = (char) (grade - 8);
        System.out.println(grade);
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        int d = sc.nextInt();
        System.out.println(d>8);
    }
}
