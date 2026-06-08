package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class System {

    private Random random = new Random();
    public void setSeed(long seed){random = new Random(seed);}

    // Размеры симуляции
    private double height = 100;
    public void setHeight(double height) {this.height = height;}

    private double width = 100;
    public void setWidth(double width) {this.width = width;}

    // Что делать с вышедщими за границу
    private BorderRule borderRule = BorderRule.WRAP;
    public void setBorderRule(BorderRule borderRule) {this.borderRule = borderRule;}

    private double dt = 1d/1025; // шаг симуляции
    private double timeScale = 1; // апдейтов за шаг
    private int maxType = 2; // максимальный тип
    private double minDistance = 1; // минимальное расстояние взаимодействие точек (типа физического размера - ближе не получится) ( что бы не сбивались в одну точку )
    private double g = 1; // гравитационная постоянная, хз вдруг понадобится

    public void setDt(double dt) {this.dt = dt;}

    public void setMaxType(int maxType) {
        if(maxType < 1) throw new IllegalArgumentException("Type can not be less then 1");
        this.maxType = maxType;
        particleForces = new double[maxType][maxType];
    }

    public void setMinDistance(double minDistance) {this.minDistance = minDistance;}

    public void setG(double g) {this.g = g;}



    private ForceFunction forceFunction = ForceFunction.InverseNLogN;
    public void setForceFunction(ForceFunction forceFunction) {this.forceFunction = forceFunction;}

    private List<Particle> particles = new ArrayList<>(200); // Все точки

    public List<Particle> getParticles() {
        return particles;
    }

    private double[][] particleForces;

    public void setParticleForces(double[][] particleForces) {
//        if (particleForces.length != maxType || particleForces[0].length != maxType)
//            throw new IllegalArgumentException("It must be square matrix with size equals maxType: " + maxType);
        this.particleForces = particleForces;
    }

    public void setParticleForce(int srcType, int dstType, double force){
        particleForces[srcType][dstType] = force;

    }
    public double getParticleForce(int srcType, int dstType){
        return particleForces[srcType][dstType];
    }

    private boolean paused = false; // пауза
    public void pause(){paused = true;}
    public void resume(){paused = false;}


    private final Vec2 tempVec = new Vec2();


    public void update(){
        if(paused) return;
        for(int i = 0; i < 10; i++)
            updatePhysic();
    }

    private void updatePhysic(){
        zeroForce();
        applyForce();
        updateSpeedAndPositions();
    }
    private void zeroForce(){
        for(var p: particles){
            p.force.x = 0;
            p.force.y = 0;
        }
    }
    private void applyForce(){
        for(int i = 0; i < particles.size() - 1; i++){
            for(int j = i + 1 ; j < particles.size(); j++){


                applyForce(particles.get(i), particles.get(j));
                applyForce(particles.get(j), particles.get(i));
            }
        }
    }

    private void applyForce(Particle from, Particle to){
//        java.lang.System.out.println("Calc force: "+from.pos.x + " " + from.pos.y);

        Particle.getDir(from,to, tempVec); // TODO проверить на закольцованность плоскости
//        java.lang.System.out.println("tempVec"+tempVec.x + " " + tempVec.y);

        double distance = tempVec.len(); // TODO проверить на < константы
//        if(distance < minDistance) distance = minDistance;
        if(distance < minDistance){
            from.speed.x *= 0.999;
            from.speed.y *= 0.999;
            double magnitude = - 1000* g *(minDistance - distance) / minDistance;
            tempVec.mul(1.0 / distance);
            tempVec.mul(magnitude);
            from.addForce(tempVec);
            return;
        }

        tempVec.mul(g
                /distance // нормализация вектора
                *forceFunction.calculate(distance) // в зависимости от расстояния
                *getParticleForce(from.getType(), to.getType())); // разные типы взаимодействия

        from.addForce(tempVec);

    }

    private void updateSpeedAndPositions(){
        for(var p : particles){
            updateSpeed(p);
            updatePosition(p);
        }
    }

    private void updateSpeed(){
        for(var p : particles)
            updateSpeed(p);
    }

    private void updateSpeed(Particle p){
        p.speed.x += p.force.x * dt;
        p.speed.y += p.force.y * dt;
    }

    private void updatePositions(){
        for(var p : particles)
            updatePosition(p);
    }

    private void updatePosition(Particle p){ // TODO проверять на выход за границы

        p.pos.x += p.speed.x * dt;
        p.pos.y += p.speed.y * dt;
    }

    public void clear(){
        particles.clear();
    }

    public void generateParticles(int types, int number){
        clear();
        particles = new ArrayList<>(number);
        particleForces = new double[types][types];
        for(int i = 0; i < number; i ++){
            particles.add(new Particle(random.nextInt(types), random.nextDouble() * width, random.nextDouble() * height));

        }

    }


}
