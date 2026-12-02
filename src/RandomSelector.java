import java.util.List;
import java.util.Random;

public class RandomSelector {

    private static final Random random = new Random();

    public static <T> T pick(List<T> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items list cannot be null or empty.");
        }
        int index = random.nextInt(items.size());
        return items.get(index);
    }
}