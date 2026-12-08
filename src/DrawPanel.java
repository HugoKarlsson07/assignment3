import java.awt.*;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements WorldObserver {
   private final World world;
   private final ImageLoader imageLoader;



    public DrawPanel(int x, int y, World world, ImageLoader imageLoader) {
        this.imageLoader = imageLoader;
        this.world = world;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }
    @Override
    public void worldChanged(){
        this.repaint();
    }


    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        if (world != null && imageLoader != null){
            for (Car car : world.getCars()){
                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());
                Image img = imageLoader.getImage(car);
                if (img != null){
                    g.drawImage(img,x,y,null);
                }
            }
        }

    }
}
