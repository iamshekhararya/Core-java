package shekhar;
import java.util.Scanner;
import java.util.Locale;

public class ps_3 {
    public static void main(String[]args){
        String name = "jack parker";
        name = name.toLowerCase();
        System.out.println(name);
        String text = "Shekhar is a programer";
        text = text.replace(" ","_");
        System.out.println(text);
        Scanner sc = new Scanner(System.in);
        String letter = "Dear <|name|>,Thanks a lot";
        letter = letter.replace("<|name|>","Rohit");
        System.out.println(letter);
        String mystring = "This String contain  double and    tripel space";
        System.out.println(mystring.indexOf("  "));
        System.out.println(mystring.indexOf("   "));
        String myletter = ("Dear shekhar\n\tyou are a java programer \n\t               \t thanks");
        System.out.println(myletter);
    }
}
