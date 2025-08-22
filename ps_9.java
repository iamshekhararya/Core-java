package shekhar;
/*class cylender {
    private int radius;
    private int height;
    public cylender(int radius, int height) {
        this.radius = radius;
        this.height = height;
        System.out.println("cylinder radius: " + radius);
        System.out.println("cylinder height: " + height);
    }
   public int getRadius() {
        return radius;
    }
    public void setradius(int i) {
        this.radius = i;
    }
    public int getHeight() {
        return height;
    }
    public void setHeight(int h) {
        this.height = h;
    }
    public double surfacearea() {
        return 2 * radius * Math.PI * height + 2 * Math.PI * radius * radius;
    }
    public double volume() {
        return Math.PI * radius * radius * height;
    }
}*/
class Rectangle{
    private int length;
    private int breath;
    public Rectangle(int length,int breath) {
        this.length = length;
        this.breath = breath;
        System.out.println("rectangle lenght: " + length);
        System.out.println("rectangle breath: " + breath);
    }
    public Rectangle(){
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
public class ps_9 {
    public static void main(String[] args) {
       /* cylender cy = new cylender(23,43);
        cy.setradius(6);
        System.out.println("radius:"+cy.getRadius());
        cy.setHeight(5);
        System.out.println("height:"+cy.getHeight());
        System.out.println("surface area: "+cy.surfacearea());
        System.out.println("volume: "+cy.volume());*/
        Rectangle re = new Rectangle(4,5);
        re.setLength(4);
        re.setBreath(5);
        System.out.println(re.getLength());
        System.out.println(re.getBreath());
    }
}
