package Button;

import javax.swing.*;
import java.awt.*;


public class ModernButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Modern Action");
        btn.setBackground(Color.LIGHT_GRAY);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.addActionListener(e -> JOptionPane.showMessageDialog(null, "Modern system updated!"));
        return btn;
    }
}
