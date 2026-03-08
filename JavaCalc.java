import javax.swing.*;
import java.awt.*;

public class JavaCalc {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Kalkulatori Im");
        JTextField display = new JTextField();
        JPanel panel = new JPanel();
        
        panel.setLayout(new GridLayout(4, 4));
        String[] buttons = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", "C", "=", "+"};

        for (String b : buttons) {
            panel.add(new JButton(b));
        }

        frame.add(display, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.setSize(300, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_EXIT_ON_CLOSE);
    }
}