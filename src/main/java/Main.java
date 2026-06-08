import processing.core.PApplet;


public class Main extends PApplet {
    private core.System system;
    public static void main(String[] args) {
        PApplet.main("Main");

    }

    // Это заменяет void setup()
    @Override
    public void settings() {
        size(1600, 1200);  // размер окна
    }

    // Это заменяет void setup()
    @Override
    public void setup() {
        system = new core.System();
        system.setHeight(1000);
        system.setWidth(1000);

        system.generateParticles(3, 300);
        system.setParticleForce(0,0,-100); // электроны
        system.setParticleForce(0,1,100);
        system.setParticleForce(0,2,-100);

        system.setParticleForce(1,0,50); // протоны
        system.setParticleForce(1,1,50);
        system.setParticleForce(1,2,0);

        system.setParticleForce(2,0,-100); // нейтроны
        system.setParticleForce(2,1,100);
        system.setParticleForce(2,2,100);
//        system.setParticleForces(
//                new double[][]{
//                        {0,10,0},
//                        {0,0,10},
//                        {10,0,0}
//                }
//        );


        // Настройки отображения
        background(0);  // черный фон
        frameRate(480);  // ограничение FPS (по желанию)
    }

    // Это заменяет void draw()
    @Override
    public void draw() {
        background(0);

        // Отрисовываем точки
        stroke(255);
        text("FPS: " + (int)(frameRate), 15, 30);
        // белый цвет точек
        strokeWeight(10);  // размер точек

        for(var p : system.getParticles()) {
            // Масштабируем координаты для отображения
            double x = p.pos.x * 1600/1000;  // умножаем для видимости
            double y = p.pos.y * 1200/1000;
            if(p.getType() == 0)stroke(255, 0, 0);
            else if(p.getType() == 1) stroke(0, 255, 0);
            else  stroke(80, 80, 255);
            point((float) x, (float) y);

            // Для отладки можно выводить в консоль
            // System.out.print(p.pos.x + " " + p.pos.y + " ");
        }
        // System.out.println();

        // Обновляем систему
        system.update();
    }

}
