import java.util.Collections;

public class HardWordGenerator extends WordGenerator {
    @Override
    protected void loadWords() {
        Collections.addAll(words,
            "computer","keyboard","elephant","triangle","airplane",
            "mountain","sandwich","building","football","electric",
            "language","internet","galaxy","bicycle","holiday",
            "diamond","picture","journey","whistle","balloon",
            "library","teacher","science","monster","capture",
            "network","rocket","planet","guitar","pencil"
        );
    }
}

