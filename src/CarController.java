import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CarController {
    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());
    CarView frame;
    private World world;

    public CarController(World world) {
        this.world = world;
    }
    public void startTimer() {
        this.timer.start();
    }
    public void stopTimer(){this.timer.stop();}
    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
                world.tick();
            }
        }
    void gas(int amount) {
        double gas = ((double) amount) / 100.0;
        world.gas(gas);
    }
    void brake(int amount){
        double brake = ((double) amount) / 100.0;
        world.brake(brake);
    }
    void turnLeft(){
        world.turnLeft();
    }

    void  turnRight(){
        world.turnRight();
    }

    void saabturboOn() {
        world.setTurboOn();
    }
    void saabturboOff(){
        world.setTurboOff();
    }


}


