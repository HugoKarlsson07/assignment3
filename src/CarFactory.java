import java.util.Random;

public class CarFactory {
    private static final Random random = new Random();

    public static Car createVolvo240() {
        return new Volvo240();
    }

    public static Car createSaab95() {
        return new Saab95();
    }

    public static Car createRandomCar() {
        if (random.nextBoolean()) {
            return createVolvo240();
        }
        return createSaab95();
    }
}

