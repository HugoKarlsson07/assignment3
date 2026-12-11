
//Only creates objects and connects them
void main() {
    World world = new World();
    world.addCar(CarFactory.createVolvo240());
    world.addCar(CarFactory.createSaab95());
    world.addCar(CarFactory.createSaab95());


    ImageLoader imageLoader = new ImageLoader();
    DrawPanel drawPanel = new DrawPanel(CarView.X,CarView.Y - 240,world, imageLoader);
    world.addObserver(drawPanel);

    CarView view = new CarView("CarsSim 1.0", drawPanel);
    CarController cc = new CarController(world, view);
    cc.startTimer();
}