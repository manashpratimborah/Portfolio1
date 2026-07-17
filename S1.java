import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.font.*;

public class S1 {
    public static void main(String[] args) {
        JLabel label = new JLabel();
        label.setFont(new Font("Times new Roman", 0, 50));
        label.setBounds(50, 50, 100, 30);
        label.setForeground(Color.red);

        


        JFrame frame = new JFrame();
        frame.setTitle("First GUI");
        frame.setBounds(120, 150, 400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.add(label);
        frame.setVisible(true);
    }
}
