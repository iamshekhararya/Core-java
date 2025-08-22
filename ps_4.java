package shekhar;
import java.util.Scanner;
public class ps_4 {
    public static void main(String[] args) {
        byte m1,m2,m3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks for physice");
        m1 = sc.nextByte();
        System.out.println("Enter your marks for chemistry");
        m2 = sc.nextByte();
        System.out.println("Enter your marks for mathamatic");
        m3 = sc.nextByte();
        float avg = m1+m2+m3/3.0f;
        System.out.println("your over persentage is:"+avg);
        if(avg>40 && m1>=33 && m2>=33 && m3>=33) {
            System.out.println("congrulation you have been pramoted");
        }
        else {
            System.out.println("sorry try again letter your not pramoted");
        }
        System.out.println("Enter your income in lakh per anum");
        float tax = 0;
        float income = sc.nextFloat();
        if (income <= 2.5f) {
            tax = tax + 0;
        } else if (income >= 2.5f && income <= 5f) {
            tax = tax + 0.05f * (income - 2.5f);
        } else if (income > 5f && income <= 10.0f) {
            tax = tax + 0.05f * (5f - 2.5f);
            tax = tax + 0.2f * (income - 5f);
        } else if (income >= 10.0f) {
            tax = tax + 0.05f *(5f-2.5f);
            tax = tax + 0.2f * (10.0f-5f);
            tax = tax + 0.3f * (income-10.0f);
        }
        System.out.println("the total tax paid by imploye = "+tax);
        System.out.println("Enter the week number and show the day of name 1-7:");
        int day = sc.nextInt();
        switch (day){
            case 1-> System.out.println("Monday");
            case 2-> System.out.println("Tuesday");
            case 3-> System.out.println("Webnesday");
            case 4-> System.out.println("Thusday");
            case 5-> System.out.println("Friday");
            case 6-> System.out.println("Saturday");
            case 7-> System.out.println("Sunday");
        }
       System.out.println("Enter the no of days in year");
        int days = sc.nextInt();
        if(days==365){
            System.out.println("This is not a leap year");
        }
        else if(days==366){
            System.out.println("This year is a leap year");
        }
        else{
            System.out.println("The enter day's number are wrong");
        }
        System.out.println("Enter the web ");
        String website = sc.next();
        if(website.endsWith("org")){
            System.out.println("This is an organization web");
        }
        else if(website.endsWith("com")){
            System.out.println("This is an commerical web");
        }
        else if(website.endsWith("in")){
            System.out.println("This is an indian web");
        }
    }
}