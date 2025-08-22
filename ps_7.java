package shekhar;
public class ps_7 {
    static void multipliction(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.format("%d X %d=%d\n", n, i, n * i);
        }
    }

    static void patten(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i + 1; j++) {
                System.out.print(" * ");
            }
            System.out.print("\n");
        }
    }

    static int sumrec(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumrec(n - 1);
    }
    static int fib(int n){
        if (n==1){
            return 0;
        }
        else if(n==2){
            return 1;
        }
        else {
            return fib(n-1)+fib(n-2);
        }
    }
    static void patten1_rec(int n){
        if (n>0){
            patten1_rec(n-1);
            for (int i=0;i<n;i++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    static int factorial(int n){
        if(n==0 || n==1){
            return 1;
        }
        else {
            return n*factorial(n-1);
        }
    }
    static int avrage(float...arr){
        int result=0;
        for (float e:arr) {
            result += e;
        }
            return result/arr.length;

    }
    static void patten2(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.print("\n");
        }
    }
    static void tem(int celsius){
        float fahrenheit = (celsius*(9/5))+32;
        System.out.println("fahrenheit: "+fahrenheit);
    }
    public static void main(String[] args) {
        //Q-->1
       // multipliction(5);
        //Q-->2
       // patten(5);
        //Q-->3
       // int c= sumrec(3);
        //System.out.println(c);
        //Q-->5
        //int c=fib(5);
        //System.out.println(c);
        //Q-->8
       // patten1_rec(6);
        //Q-->example
       // int result =factorial(3);
        //System.out.println(result);
        //Q-->6
      // float c= avrage(5,5,5,5,5);
        //System.out.println(c);
        //patten2(6);
        tem(0);

    }
}
