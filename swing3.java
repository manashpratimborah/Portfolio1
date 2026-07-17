import javax.swing.JLabel;
import javax.swing.*;
import java.awt.*;

public class swing3 {
    public static void main (String[]args){
        // JLabel label = new JLabel();
        JFrame frame = new JFrame();
        frame.setTitle("fuck me");
        JLabel label = new JLabel();
        label.setText("moi manash");
        label.setVerticalAlignment(JLabel.CENTER);
        label.setHorizontalAlignment(JLabel.CENTER);
        ImageIcon icon = new ImageIcon();
        label.setIcon(icon);
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.TOP);
        label.setForeground(Color.blue);
        label.setFont(new Font("MV Boli",Font.BOLD,40));
        // JLabel Border = new JLabel();
        // Border border = BorderFactory.createLineBorder(Color.yellow,4);
        // label.setBorder(border);
        frame.setBounds(500, 200, 500, 500);
        frame.setMinimumSize(new Dimension(50,50));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.cyan);

       

       frame.add(label);
       frame.setVisible(true);

    }
    
}
