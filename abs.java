package shekhar;
abstract class pen{
    abstract void write();
}
interface Animal{
    void eat();
    void sleep();
}
class fountenpen extends pen implements Animal{
    @Override
    public void eat() {
        System.out.println("Barger");
    }

    @Override
    public void sleep() {
        System.out.println(" Bed");
    }

    public void write(){
        System.out.println("Writting");
    }
}
public class abs {
    public static void main(String[] args) {
        fountenpen f = new fountenpen();
        f.write();
        f.eat();

    }
}
