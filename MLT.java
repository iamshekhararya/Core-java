package shekhar;
class practice extends Thread{
    public void run(){
        int i = 0;
        while (i<10){
            System.out.println("good morning");
            i++;
        }
    }
}

public class MLT {
    public static void main(String[] args) {
        practice p = new practice();
        p.run();
    }
}
