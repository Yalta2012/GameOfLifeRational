package core;

public class Particle {
    private int type;
    public Vec2 pos;
    public Vec2 speed = new Vec2(0,0);
    public Vec2 force = new Vec2(0,0);

    public Particle(int type, double x, double y){
        this.type = type;
        this.pos = new Vec2(x,y);
//        java.lang.System.out.println("create par: "+this.pos.x + " " + this.pos.y);

    }

    public void setPos(double x, double y){
        pos.set(x,y);
    }

    public static void getDir(Particle from, Particle to, Vec2 result){
        Vec2.sub(to.pos, from.pos, result);
    }

    public void addForce(Vec2 v){
        force.add(v);
    }

    public int getType() {
        return type;
    }


}
