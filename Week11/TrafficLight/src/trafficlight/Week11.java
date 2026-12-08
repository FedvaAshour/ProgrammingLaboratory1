
package trafficlight;
import javax.swing.*;
import java.awt.*;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.Timer;
 
public class Week11 extends JPanel{
private int seconds = 0;
    private Timer timer;

    public Week11() {
        setBackground(Color.WHITE);

        timer = new Timer(1000, e -> {
            seconds++;

            if (seconds > 20) {
                seconds = 0;
            }

            repaint();
        });

        timer.start();
    }

    public void restart() {
        seconds = 0;
        repaint();
        timer.restart();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(55, 30, 100, 270);

        boolean isRed = seconds <= 10;
        boolean isYellow = seconds > 10 && seconds <= 13;
        boolean isGreen = seconds > 13;
        
        String colorName;
        int phaseSecond;

        if (isRed) {
            colorName = "Red";
            phaseSecond = seconds; // 0..9
        } else if (isYellow) {
            colorName = "Yellow";
            phaseSecond = seconds - 10; // 0..2
        } else {
            colorName = "Green";
            phaseSecond = seconds - 13; // 0..6
        }
        
        g.setColor(Color.black);
        g.drawString("Color: " + colorName + " " + phaseSecond + "s", 45, 22);

        g.setColor(isRed ? Color.RED.brighter() : Color.red.darker());
        g.fillOval(70, 45, 70, 70);


        g.setColor(isYellow ? Color.YELLOW.brighter() :Color.yellow.darker());
        g.fillOval(70, 130, 70, 70);

       
        g.setColor(isGreen ? Color.GREEN.brighter() :Color.GREEN.darker());
        g.fillOval(70, 215, 70, 70);
    }
    
    

    public static void main(String[] args) {
      JFrame frame = new JFrame("Traffic Light Controller");
        frame.setSize(220, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Week11 panel = new Week11();
        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> panel.restart());

        frame.add(panel, BorderLayout.CENTER);
        frame.add(restartButton, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
    
}
