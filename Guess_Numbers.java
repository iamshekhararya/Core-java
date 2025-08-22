package shekhar;
import java.util.Scanner;
import java.util.Random;
class Game{
    public int number;
    public int userinput;
    public int noofguess = 0;

    public int getNoofguess() {
        return noofguess;
    }

    public void setNoofguess(int noofguess) {
        this.noofguess = noofguess;
    }
    Game(){
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }
    void takeuserinput(){
        System.out.println("Guess the Number:");
        Scanner sc = new Scanner(System.in);
        userinput = sc.nextInt();
    }
    boolean incorrectnumber(){
        noofguess++;
        if(userinput==number){
            System.out.format("Yes you are guess it right ,it was %d \n you guessed it in  %d Attempts:",number,noofguess);
        }
        else if (userinput<number) {
            System.out.println("Too low.....");
        }
        else if (userinput>number){
            System.out.println("Too high");
        }
        return false;
        }
    }
public class Guess_Numbers {
    public static void main(String[] args) {
        Game G= new Game();
        boolean b = false;
        while (!b){
            G.takeuserinput();
            G.incorrectnumber();
        }
    }
}
