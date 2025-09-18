import java.util.*;

public abstract class WordGenerator {
    protected List<String> words = new ArrayList<>();
    protected Random random = new Random();

    protected abstract void loadWords();

    public String getRandomWord() {
        return words.get(random.nextInt(words.size()));
    }
}

