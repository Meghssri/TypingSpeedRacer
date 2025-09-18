import java.util.Collections;

public class EasyWordGenerator extends WordGenerator {
    @Override
    protected void loadWords() {
        Collections.addAll(words,
            "cat","dog","sun","car","box","hat","pen","cup","bus","fan",
            "bat","egg","key","lip","man","net","owl","pig","rat","top",
            "jam","ice","run","toy","gum","cap","ear","bug","red","map"
        );
    }
}


