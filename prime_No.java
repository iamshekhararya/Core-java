package shekhar;
import java.util.*;

public class prime_No {
    public static void main(String[] args) {
        System.out.println("1 to 100 Prime no:");
        for (int i=2;i<=100;i++){
            int count=0;
            for (int j=i;j>=1;j--) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count==2){
                    System.out.println(i);

            }
        }
    }
}
