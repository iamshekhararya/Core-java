package shekhar;

import java.util.*;

class A1{
    public void M1(){
        System.out.println("I am a Method");
    }
    public void Array(){
        int marks[] = {1,5,6,4,6,4};
        for (int i = 0; i<marks.length; i++){
            System.out.println(marks[i]);
        }
        int sum =0;
        for (int e: marks){
            sum =sum+e;
        }
        System.out.println("sum ="+sum);
    }
    public void A1(){
        System.out.println("I am a constructor");
    }
    public void A1(int a){
        if (a==2) {
            System.out.println("I am a second constructor =" + a);
        }else {
            System.out.println("your are press the wrong key");}
    }
    public void S1(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of array:");
        int a = sc.nextInt();
        int M1[] = new int[a];
        for (int i=0; i<a; i++){
            System.out.println("input array elements:");

            M1[i] = sc.nextInt();
        }
        System.out.println("the Array :");
        for (int i =0; i<a;i++){
            System.out.println(M1[i]);
        }


    }
}
class B1 extends A1{
    public void star(int n){
        for (int i = 0; i<n; i++){
            for (int j=0;j<i;j++){
                System.out.print(" * ");
            }
            System.out.println(" ");
        }
    }
   @Override
    public void M1(){
        System.out.println("I am a Method override");
    }


    public void star1(int n){
        for (int i = n; i>0; i--){
            for (int j=0;j<i;j++){
                System.out.print(" * ");
            }
            System.out.println(" ");
        }
    }
}

public class exam_practice {
    public static void main(String[] args) {
       //A1 a = new A1();
        //a.Array();
        B1 b = new B1();
       // b.Array();
        b.S1();
       // b.star1(5);
    }

    public void S1() {

    }
}
