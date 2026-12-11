import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// The controller turns clocks in the view into commands to the model
// The view does not know about the controller; the controller registers what should happen on each button

public class CarController {
    private final int delay = 50;
    private final Timer timer = new Timer(delay, new TimerListener());
    private final World world;
    private final CarView view;

    public CarController(World world, CarView view) {
        this.world = world;
        this.view = view;
        registerActions();
    }

    private void registerActions() {
        view.onGas(e -> world.gas(view.getGasAmount() / 100.0));
        view.onBrake(e -> world.brake(view.getGasAmount() / 100.0));
        view.onTurnLeft(e -> world.turnLeft());
        view.onTurnRight(e -> world.turnRight());
        view.onTurboOn(e -> world.setTurboOn());
        view.onTurboOff(e -> world.setTurboOff());
        view.onStart(e -> startTimer());
        view.onStop(e -> stopTimer());
        view.onAddCar(e -> world.addCar(CarFactory.createRandomCar()));
        view.onRemoveCar(e -> world.removeCar());
    }

    public void startTimer() {
        timer.start();
    }

    public void stopTimer() {
        timer.stop();
    }

    //Each step the TimerListener tells the model to move all cars
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            world.tick();
        }
    }
}




