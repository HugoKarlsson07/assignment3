import java.util.ArrayList;
import java.util.List;

public class World{
    private final List<Car> cars = new ArrayList<>();
    private final List<WorldObserver> observers = new ArrayList<>();

    public List<Car> getCars() {
        return cars;
    }
    public void addCars(Car car){
        cars.add(car);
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
