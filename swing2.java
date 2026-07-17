import javax.swing.*;
import java.awt.*;


public class swing2 {
    public static void main(String []args){
        JFrame frame = new JFrame();
        frame.setTitle("first swing");
        // frame.setSize(400,400);
        frame.setBounds(400,200,400,400);
        // Dimension dim = new Dimension(100,100);
        // frame.setMinimumSize(dim);
        frame.setMinimumSize(new Dimension (100,100));
        
        
        frame.getContentPane().setBackground(Color.BLUE);
        ImageIcon logo = new ImageIcon("logo.jpg");
        frame.setIconImage(logo.getImage());
        

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
    
}
