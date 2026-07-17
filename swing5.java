import javax.swing.*;

public class swing5 {
     public static void main(String[]args){
        JFrame frame = new JFrame();
        frame.setTitle("my,button");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JButton btn1 = new JButton("Button1");

        JButton btn2 = new JButton();
        btn2.setText("Button2");

        JButton btn3 = new JButton();
        btn3.setText("Button3");




        frame.setBounds(500, 200, 400, 400);
        frame.setSize(500,500);
        frame.add(btn1);
        frame.add(btn3);
        frame.add(btn2);
        setLayout(Null);
        frame.setVisible(true);
     }
}
