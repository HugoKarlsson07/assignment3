import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ImageLoader {
    private BufferedImage volvoImage;
    private  BufferedImage saabImage;

    public ImageLoader(){
        try {
            volvoImage = ImageIO.read(ImageLoader.class.getResourceAsStream("pics/Volvo240.jpg"));
            saabImage = ImageIO.read(ImageLoader.class.getResourceAsStream("pics/Saab95.jpg"));
        } catch (IOException | IllegalArgumentException ex) {
            ex.printStackTrace();

        }
    }
    public Image getImage(Drawable drawable){
        if (drawable.getModelName().equals("Volvo240")){
            return volvoImage;
        } else if (drawable.getModelName().equals("Saab95")) {
            return saabImage;
        }
        return null;
    }
}
