package shekhar;
class Rectangle2 {
    public int length;
    public int width;

    Rectangle2() {
        System.out.println("I am 1st constrater of Rectangle2:");
    }

   Rectangle2(int a, int b) {
        this.length = a;
        this.width = b;
        System.out.format("I am 2nd constrater of Rectangle2: this is lenth :%d, width %d ", a, b);
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int b) {
        this.width = b;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int a) {
        this.length = a;
    }

    public double area() {
        return this.length*this.width;
    }
}
class cuboid extends Rectangle2{
        public int height;
        cuboid(int a,int b,int h){
            super(a,b);
            System.out.println("this is a area of cuboid:");
            this.height = h;
        }
    cuboid(){
        System.out.println("this is a area of cuboid:");
    }
    public double volume(){
            return this.length*this.width*this.height;
    }
       public double areaofcuboid(){
            return 2*(this.length*this.width+this.width*this.height+this.height*this.length);
        }
}
public class ps_10 {
    public static void main(String[] args) {
        //Rectangle2 r2 = new Rectangle2();
        Rectangle2 r = new cuboid();
        r.setLength(4);
        r.setWidth(5);
        System.out.println("length:"+r.getLength());
        System.out.println("width:"+r.getWidth());
        cuboid c = new cuboid(2,4,5);
        System.out.println("area of cuboid:"+c.areaofcuboid());
        System.out.println("area of rectangle:"+r.area());
        System.out.println("volume of cuboid:"+c.volume());
    }
}
