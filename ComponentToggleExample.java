import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class ComponentToggleExample {
    public static void main(String[] args) {
        // Create the main window frame
        JFrame frame = new JFrame("Toggle Components Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));

        // 1. Create the Master Checkbox
        JCheckBox masterCheckbox = new JCheckBox("Enable Form Fields");

        // 2. Create the dependent components
        JLabel label = new JLabel("Username:");
        JTextField textField = new JTextField(15);
        JButton submitButton = new JButton("Submit");

        // 3. Set initial state (components start disabled)
        label.setEnabled(false);
        textField.setEnabled(false);
        submitButton.setEnabled(false);

        // 4. Add an ItemListener to the checkbox
        masterCheckbox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                // Check if the checkbox is selected (1) or deselected (2)
                boolean isSelected = (e.getStateChange() == ItemEvent.SELECTED);
                
                // Enable or disable components based on the checkbox state
                label.setEnabled(isSelected);
                textField.setEnabled(isSelected);
                submitButton.setEnabled(isSelected);
            }
        });

        // Add everything to the frame
        frame.add(masterCheckbox);
        frame.add(label);
        frame.add(textField);
        frame.add(submitButton);

        // Center and display the window
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
