import javax.swing.*;


import java.awt.*;

import java.awt.event.ActionListener;

/**
 * This class represents the full view of the MVC pattern of your car simulator.
 * It is "dumb": it does not know about the controller or the model.
 * It only shows components and lets others register what should happen
 * when a button is clicked (onGas, onBrake, ...).
 **/

public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 600;

    private final DrawPanel drawPanel;
    private final JPanel controlPanel = new JPanel();

    private final JPanel gasPanel =new JPanel();
    private JSpinner gasSpinner;
    private final JLabel gasLabel = new JLabel("Amount of gas");

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Saab Turbo on");
    private final JButton turboOffButton = new JButton("Saab Turbo off");
    private final JButton addCarButton = new JButton("Add car");
    private final JButton removeCarButton = new JButton("Remove car");

    private final JButton startButton = new JButton("Start All cars");
    private final JButton stopButton = new JButton("Stop all cars");

    // Constructor
    public CarView(String framename, DrawPanel drawPanel) {
        this.drawPanel = drawPanel;
        initComponents(framename);
    }

    // The spinner already holds the gas amount, so we read it from there
    public int getGasAmount() {
        return (int) gasSpinner.getValue();
    }

    // Let others decide what happens when a button is clicked
    public void onGas(ActionListener l) { gasButton.addActionListener(l); }
    public void onBrake(ActionListener l) { brakeButton.addActionListener(l); }
    public void onTurnLeft(ActionListener l) { leftButton.addActionListener(l); }
    public void onTurnRight(ActionListener l) { rightButton.addActionListener(l); }
    public void onTurboOn(ActionListener l) { turboOnButton.addActionListener(l); }
    public void onTurboOff(ActionListener l) { turboOffButton.addActionListener(l); }
    public void onStart(ActionListener l) { startButton.addActionListener(l); }
    public void onStop(ActionListener l) { stopButton.addActionListener(l); }
    public void onAddCar(ActionListener l) { addCarButton.addActionListener(l); }
    public void onRemoveCar(ActionListener l) { removeCarButton.addActionListener(l); }

    // Sets everything in place and fits everything
    // TODO: Take a good look and make sure you understand (roughly) how these methods and components work
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(50, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2,4));

        controlPanel.add(gasButton, 0); //done
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2); //done
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X/2)+4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);

        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(stopButton);


        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}