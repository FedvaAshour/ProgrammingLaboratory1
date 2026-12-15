
package week12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Week12 extends JFrame {

    private final JLabel elapsedLabel;
    private final JTextArea recordedArea;
    private final Timer timer;

    private int elapsedSeconds = 0;
    private int recordCount = 0;

    public Week12() {
        setTitle("Lab Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 260);
        setLocationRelativeTo(null);

        // 1. Display (Elapsed time)
        elapsedLabel = new JLabel(formatTime(0), SwingConstants.CENTER);
        elapsedLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        elapsedLabel.setBorder(BorderFactory.createTitledBorder("Elapsed time"));

        // Controls
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 8, 8));
        buttonGrid.add(startButton);
        buttonGrid.add(stopButton);
        buttonGrid.add(recordButton);
        buttonGrid.add(restartButton);

        JPanel controlsPanel = new JPanel(new BorderLayout());
        controlsPanel.setBorder(BorderFactory.createTitledBorder("Controls"));
        controlsPanel.add(buttonGrid, BorderLayout.CENTER);

        // Recorded times
        recordedArea = new JTextArea(6, 14);
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(recordedArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recorded times"));

        // Layout
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(elapsedLabel);
        topPanel.add(controlsPanel);
        topPanel.add(scrollPane);

        add(topPanel, BorderLayout.CENTER);

        // 2. Single javax.swing.Timer (1 second = 1000 ms)
        timer = new Timer(1000, (ActionEvent e) -> {
            elapsedSeconds++;
            elapsedLabel.setText(formatTime(elapsedSeconds));
        });

        // Start: tekrar tıklamalarda hızın bozulmaması için çalışmıyorsa başlatılır
        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        // Stop: sayacı durdurur, süreyi ekranda tutar
        stopButton.addActionListener(e -> timer.stop());

        // 3. Record: o an ekranda görünen süreyi alt satıra ekler
        recordButton.addActionListener(e -> {
            recordCount++;
            String entry = recordCount + " " + elapsedLabel.getText();
            if (recordedArea.getText().isEmpty()) {
                recordedArea.setText(entry);
            } else {
                recordedArea.append("\n" + entry);
            }
        });

        // 4. Restart: 00:00'a döner, kayıtları temizler ve hemen saymaya başlar
        restartButton.addActionListener(e -> {
            timer.stop();
            elapsedSeconds = 0;
            recordCount = 0;
            elapsedLabel.setText(formatTime(0));
            recordedArea.setText("");
            timer.start();
        });
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Week12().setVisible(true));
    }
}