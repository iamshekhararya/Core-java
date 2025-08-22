package shekhar;
class circle1{
    public int radius;
    public circle1(){
        System.out.println("I am non param of circle");
    }
    public circle1(int r){
        this.radius = r;
        System.out.println("I am circle parametized");
    }
    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
}
class cylinder extends circle1{
    public int height;
    cylinder(int r, int h){
        super(r);
        System.out.println("I am cyliender parametrized constrater:");
        this.height = h;
    }
    cylinder(){
        System.out.println("I am cyliender parametrized constrater 2:");
    }
    public double volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
}
public class CH_10_Ps_10 {
    public static void main(String[] args) {
     /*   circle1 c = new cylinder(4,6);
        c.area();
        circle1 cr = new circle1();
        cr.setRadius(2);
        System.out.println(cr.getRadius());
        System.out.println(cr.area());*/
        cylinder cy = new cylinder(6,7);
        System.out.println(cy.volume());
    }
}
