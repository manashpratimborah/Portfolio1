import javax.swing.*;
import java.awt.*;


public class swing4 {
    public static void main(String[]args){
     
     JPanel redpanel = new JPanel();
     redpanel.setBackground(Color.RED);
     redpanel.setBounds(0, 0, 250, 250);

       JPanel bluepanel = new JPanel();
     bluepanel.setBackground(Color.BLUE);
     bluepanel.setBounds(250, 0, 250, 250);

     






      JFrame frame = new JFrame();
      frame.setTitle("MY NAME");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JLabel label = new JLabel();
      ImageIcon icon = new ImageIcon("Deal.png");
      label.setText("hey,it me");
      
      label.setFont(new Font("MV Boli",Font.BOLD,30));
      label.setVerticalAlignment(JLabel.TOP);
      label.setHorizontalAlignment(JLabel.LEFT);
      label.setText("hi,manash");
      label.setHorizontalAlignment(JLabel.RIGHT);
      label.setVerticalAlignment(JLabel.TOP);
      frame.getContentPane().setBackground(Color.yellow);
      frame.setBounds(500, 200, 500, 500);

      frame.add(label);
      frame.setVisible(true);
      redpanel.setLayout(null);
      frame.add(redpanel);
      frame.add(bluepanel);
    }
    
}
