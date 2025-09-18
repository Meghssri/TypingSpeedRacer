import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;

public class TypingSpeedRacer extends Frame implements ActionListener {
    private Player player;
    private WordGenerator wordGenerator;

    private Label wordLabel, timerLabel, scoreLabel, titleLabel;
    private TextField inputField;
    private Button startButton, easyButton, hardButton;

    private Timer gameTimer;
    private int timeLeft = 30;
    private String currentWord;

    public TypingSpeedRacer() {
        setTitle("Typing Speed Racer (AWT)");
        setSize(500, 300);
        setLayout(new BorderLayout());

        // Title
        titleLabel = new Label("Typing Speed Racer", Label.CENTER);
        titleLabel.setFont(new Font("Verdana", Font.BOLD, 22));
        titleLabel.setBackground(Color.DARK_GRAY);
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel, BorderLayout.NORTH);

        // Center panel
        Panel centerPanel = new Panel(new GridLayout(4, 1, 5, 5));

        wordLabel = new Label("Choose Difficulty", Label.CENTER);
        wordLabel.setFont(new Font("Arial", Font.BOLD, 24));
        wordLabel.setForeground(Color.BLUE);
        centerPanel.add(wordLabel);

        inputField = new TextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 20));
        inputField.setEnabled(false);
        inputField.addActionListener(this);
        centerPanel.add(inputField);

        // Difficulty buttons
        Panel difficultyPanel = new Panel(new FlowLayout());
        easyButton = new Button("Easy Mode");
        hardButton = new Button("Hard Mode");

        easyButton.addActionListener(e -> setMode("easy"));
        hardButton.addActionListener(e -> setMode("hard"));

        difficultyPanel.add(easyButton);
        difficultyPanel.add(hardButton);

        centerPanel.add(difficultyPanel);

        // Start button
        startButton = new Button("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setEnabled(false);
        startButton.addActionListener(e -> startGame());
        centerPanel.add(startButton);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel
        Panel bottomPanel = new Panel(new GridLayout(1, 2));
        scoreLabel = new Label("Score: 0", Label.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        scoreLabel.setForeground(Color.GREEN);

        timerLabel = new Label("Time: " + timeLeft, Label.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);

        bottomPanel.add(scoreLabel);
        bottomPanel.add(timerLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        // Close action
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Select difficulty mode
    private void setMode(String mode) {
        player = new Player("Player 1");
        if (mode.equalsIgnoreCase("easy")) {
            wordGenerator = new EasyWordGenerator();
        } else {
            wordGenerator = new HardWordGenerator();
        }
        wordGenerator.loadWords();
        wordLabel.setText("Selected: " + mode.toUpperCase());
        startButton.setEnabled(true);
    }

    private void startGame() {
        scoreLabel.setText("Score: 0");
        player = new Player("Player 1"); // reset score
        timeLeft = 30;
        startButton.setEnabled(false);
        inputField.setEnabled(true);
        inputField.setText("");
        inputField.requestFocus();
        nextWord();

        gameTimer = new Timer();
        gameTimer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                timeLeft--;
                timerLabel.setText("Time: " + timeLeft);
                if (timeLeft <= 0) {
                    gameTimer.cancel();
                    endGame();
                }
            }
        }, 1000, 1000);
    }

    private void nextWord() {
        currentWord = wordGenerator.getRandomWord();
        wordLabel.setText(currentWord);
        inputField.requestFocus(); // keep focus on input
    }

    private void endGame() {
        inputField.setEnabled(false);
        startButton.setEnabled(true);
        wordLabel.setText("Game Over!");

        // Dialog with proper close button
        Dialog d = new Dialog(this, "Result", true);
        d.setLayout(new FlowLayout());
        d.add(new Label("Your Score: " + player.getScore()));

        Button ok = new Button("OK");
        ok.addActionListener(e -> d.dispose());
        d.add(ok);

        // Add WindowListener to handle X button
        d.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                d.dispose();
            }
        });

        d.setSize(250, 120);
        d.setLocationRelativeTo(this);
        d.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String typed = inputField.getText().trim();
        if (typed.equalsIgnoreCase(currentWord)) {
            player.incrementScore();
            scoreLabel.setText("Score: " + player.getScore());
        }
        inputField.setText("");
        nextWord();
    }

    public static void main(String[] args) {
        new TypingSpeedRacer();
    }
}

