package shekhar;
class employee{
    int salary;
    String name;
    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void getname(String n){
        name =n;
    }
}
class cellphone{
    public void ring(){
        System.out.println("Ringining....");
    }
    public void vibe(){
        System.out.println("Vibrating....");
    }
    public void callfriend(){
        System.out.println("calling rohit...");
    }
}
class squre{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}
class rectangle{
    int length;
    int breath;
    public int area(){
        return length*breath;
    }
}
class circle{
    float r;
    public float area(){
        return (22/7)*r*r;
    }
}
class Tommy{
    public void hit(){
        System.out.println("Hitting...");
    }
    public void run(){
        System.out.println("Running...");
    }
    public void fire(){
        System.out.println("Fireing...");
    }
}
public class ps_8 {
    public static void main(String[] args) {
     /*   employee shekhar = new employee();
        shekhar.name ="shekahrArya";
        shekhar.salary=50000;
        System.out.println(shekhar.getName());
        System.out.println(shekhar.getSalary());
        cellphone nokia = new cellphone();
        nokia.vibe();
        nokia.ring();
        nokia.callfriend();
        squre sq =new squre();
        sq.side=5;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());
        rectangle re = new rectangle();
        circle ci = new circle();
        re.length = 5;
        re.breath = 6;
        ci.r = 2;
        System.out.println("Rectangle area:"+re.area());
        System.out.println("circle area:"+ci.area());*/
        Tommy tm = new Tommy();
        tm.run();
        tm.fire();
        tm.hit();
        
    }
}