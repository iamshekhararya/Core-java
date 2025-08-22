package shekhar;
class Rectangle1{
    private int length;
    private int breath;
   public Rectangle1(int length,int breath) {
        this.length = length;
        this.breath = breath;
    }

    public Rectangle1(){
         this.length =4;
         this.breath = 5;
     }
    public void setLength(int i){
        this.length = i;
    }
    public void setBreath(int j){
        this.breath = j;
    }
    public int getLength(){
        return length;
    }

    public int getBreath() {
        return breath;
    }
}

public class ps_9p2 {
    public static void main(String[] args) {
        Rectangle1 Re = new Rectangle1(4,7);
      //  Re.setLength(6);
       // Re.setBreath(7);
        System.out.println("length: "+Re.getLength());
        System.out.println("breath: "+Re.getBreath());
    }
}
