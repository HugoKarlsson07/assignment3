import javax.swing.*;

void main() {
    World world = new World();
    world.addCars(new Volvo240());
    world.addCars(new Saab95());

    Saab95 saab = new Saab95();
    saab.setY(100);
    saab.setX(100);
    world.addCars(saab);

    ImageLoader imageLoader = new ImageLoader();
    DrawPanel drawPanel= new DrawPanel(CarView.X,CarView.Y - 240,world,imageLoader);
    world.addObserver(drawPanel);

    CarController cc = new CarController(world);
    cc.frame = new CarView("CarsSim 1.0", cc, drawPanel);
    cc.startTimer();
}