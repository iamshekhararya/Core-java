package shekhar;
class phone{
    public void greet(){
        System.out.println("Good Mornning");
    }
    public void name(){
        System.out.println("I am a simple phone");
    }
    public void Swaget(){
        System.out.println("Aapka swaget hai");
    }
}
class Smartphone extends phone{
   /* public void Swaget(){
        System.out.println("Aapka swaget hai");
    }*/
    public void name(){
        System.out.println("I am a smartphone");
    }
}
public class Dynamic_method_dispatch {
    public static void main(String[] args) {
        phone p = new Smartphone();
        p.greet();
        p.Swaget();
        p.name();
    }
}
