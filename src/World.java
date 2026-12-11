import java.util.ArrayList;
import java.util.List;

public class World implements ReadableWorld {
    public static final int MAX_CARS = 10;
    private final List<Car> cars = new ArrayList<>();
    private final List<WorldObserver> observers = new ArrayList<>();

    @Override
    public List<Drawable> getDrawables() {
        return List.copyOf(cars);
    }
    public boolean addCar(Car car) {
        if (car == null || cars.size() >= MAX_CARS) {
            return false;
        }
        int index = cars.size();
        car.setX((index / 4) * 120);
        car.setY((index % 4) * 90);
        cars.add(car);
        notifyObservers();
        return true;
    }

    public void removeCar() {
        if (cars.isEmpty()) {
            return;
        }
        cars.remove(cars.size() - 1);
        notifyObservers();
    }


    public void addObserver(WorldObserver o){
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    public void notifyObservers() {
        for (WorldObserver observer: observers){
            observer.worldChanged();
        }
    }

    public void tick(){
        for (Car car: cars){
            car.move();
        }
        notifyObservers();
    }
    public void gas(double amount){
        for (Car car: cars){
            car.gas(amount);
        }
        notifyObservers();
    }

    public void brake(double amount){
        for (Car car: cars){
            car.brake(amount);
        }
        notifyObservers();
    }

    public void turnLeft(){
        for (Car car: cars){
            car.turnLeft();
        }
        notifyObservers();
    }
    public void turnRight(){
        for (Car car: cars){
            car.turnRight();
        }
        notifyObservers();
    }

    public void setTurboOn() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOn();
            }
        }
    }

    public void setTurboOff() {
        for (Car car : cars) {
            if (car instanceof Saab95) {
                ((Saab95) car).setTurboOff();
            }
        }
    }
}
