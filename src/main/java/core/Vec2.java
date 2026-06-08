package core;

public class Vec2 {
    public double x;
    public double y;

    public Vec2(){x = 0; y = 0;}

    public Vec2(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void set(double x, double y){
        this.x = x;
        this.y = y;
    }

    public void set(Vec2 other){
        this.x = other.x;
        this.y =other.y;
    }

    public void add(Vec2 other){
        x += other.x;
        y += other.y;
    }

    public static void add(Vec2 v1, Vec2 v2, Vec2 res){
        res.x = v1.x + v2.x;
        res.y = v1.y + v2.y;
    }

    public static void sub(Vec2 v1, Vec2 v2, Vec2 res){
        res.x = v1.x - v2.x;
        res.y = v1.y - v2.y;
//        java.lang.System.out.println("XXX:"+v1.x + " " + v2.x);

    }

    public void mul(double num){
        x*=num;
        y*=num;
    }
    public void div(double num){
        x/=num;
        y/=num;
    }

    public static void set(Vec2 src, Vec2 dst){
        dst.x = src.x;
        dst.y = src.y;
    }

    public static double len(Vec2 src){
        return Math.sqrt(src.x * src.x + src.y * src.y);
    }
    public double len(){return len(this);}

}
