package shekhar;
class one{
    public void A(){
        System.out.println(" This is a A class ");
    }
}
class Two extends one{
    public void A() {
        System.out.println(" This is a B class ");
    }
}
public class overrided {
    public static void main(String[] args) {
        //one a = new one();
        Two b = new Two();
        one a = new Two();
        a.A();
        b.A();
    }
}


