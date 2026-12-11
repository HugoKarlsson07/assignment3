import java.awt.*;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements WorldObserver {
   private final ReadableWorld world;
   private final ImageLoader imageLoader;



    public DrawPanel(int x, int y, ReadableWorld world, ImageLoader imageLoader) {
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

        for (Drawable drawable : world.getDrawables()){
            int x = (int) Math.round(drawable.getX());
            int y = (int) Math.round(drawable.getY());
            Image img = imageLoader.getImage(drawable);
            if (img != null){
                g.drawImage(img, x, y, null);

                }
            }
        }
    }

