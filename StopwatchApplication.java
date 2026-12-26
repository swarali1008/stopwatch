import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StopwatchApplication extends JFrame {

    private JLabel timeLabel;
    private JLabel statusLabel;
    private DefaultListModel<String> lapModel;
    private JList<String> lapList;
    private Timer timer;

    private long startTime;
    private long elapsedTime;
    private int lapCount;
    private boolean running;

    public StopwatchApplication() {
        setTitle("Stopwatch Application");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(242, 246, 252));
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        JLabel heading = new JLabel("STOPWATCH", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(24, 50, 95));

        timeLabel = new JLabel("00:00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 52));
        timeLabel.setForeground(new Color(24, 50, 95));

        statusLabel = new JLabel("Ready to start", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(90, 100, 115));

        JPanel displayPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        displayPanel.setOpaque(false);
        displayPanel.add(heading);
        displayPanel.add(timeLabel);
        displayPanel.add(statusLabel);

        JButton startButton = new JButton("Start");
        JButton pauseButton = new JButton("Pause");
        JButton lapButton = new JButton("Lap");
        JButton resetButton = new JButton("Reset");

        styleButton(startButton, new Color(0, 153, 110), Color.WHITE);
        styleButton(pauseButton, new Color(230, 165, 40), Color.WHITE);
        styleButton(lapButton, new Color(0, 130, 190), Color.WHITE);
        styleButton(resetButton, new Color(225, 231, 240), new Color(35, 45, 60));

        startButton.addActionListener(e -> startStopwatch());
        pauseButton.addActionListener(e -> pauseStopwatch());
        lapButton.addActionListener(e -> recordLap());
        resetButton.addActionListener(e -> resetStopwatch());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.add(startButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(lapButton);
        buttonPanel.add(resetButton);

        lapModel = new DefaultListModel<>();
        lapList = new JList<>(lapModel);
        lapList.setFont(new Font("Arial", Font.PLAIN, 14));
        lapList.setFixedCellHeight(28);

        JScrollPane lapScrollPane = new JScrollPane(lapList);
        lapScrollPane.setBorder(BorderFactory.createTitledBorder("Lap Times"));

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(lapScrollPane, BorderLayout.CENTER);

        mainPanel.add(displayPanel, BorderLayout.NORTH);
        mainPanel.add(bottomPanel, BorderLayout.CENTER);

        add(mainPanel);

        timer = new Timer(10, e -> updateDisplay());
    }

    private void styleButton(JButton button, Color background, Color foreground) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 8, 11, 8));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void startStopwatch() {
        if (!running) {
            startTime = System.currentTimeMillis() - elapsedTime;
            timer.start();
            running = true;
            statusLabel.setText("Stopwatch is running");
        }
    }

    private void pauseStopwatch() {
        if (running) {
            elapsedTime = System.currentTimeMillis() - startTime;
            timer.stop();
            running = false;
            updateDisplay();
            statusLabel.setText("Stopwatch paused");
        }
    }

    private void recordLap() {
        if (running) {
            lapCount++;
            String lapTime = formatTime(System.currentTimeMillis() - startTime);
            lapModel.addElement("Lap " + lapCount + "     " + lapTime);
            statusLabel.setText("Lap " + lapCount + " recorded");
        } else {
            statusLabel.setText("Start the stopwatch before recording a lap");
        }
    }

    private void resetStopwatch() {
        timer.stop();
        running = false;
        elapsedTime = 0;
        startTime = 0;
        lapCount = 0;
        lapModel.clear();
        timeLabel.setText("00:00:00");
        statusLabel.setText("Stopwatch reset");
    }

    private void updateDisplay() {
        long currentTime = running
                ? System.currentTimeMillis() - startTime
                : elapsedTime;

        timeLabel.setText(formatTime(currentTime));
    }

    private String formatTime(long milliseconds) {
        long minutes = milliseconds / 60000;
        long seconds = (milliseconds / 1000) % 60;
        long centiseconds = (milliseconds / 10) % 100;

        return String.format("%02d:%02d:%02d",
                minutes, seconds, centiseconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StopwatchApplication app = new StopwatchApplication();
            app.setVisible(true);
        });
    }
}
