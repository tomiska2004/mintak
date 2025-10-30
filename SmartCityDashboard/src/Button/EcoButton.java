package Button;

import javax.swing.*;
import java.awt.*;

public class EcoButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Eco Boost");
        btn.setBackground(new Color(120, 200, 120));
        btn.setFont(new Font("Serif", Font.BOLD, 14));
        btn.addActionListener(e -> JOptionPane.showMessageDialog(null, "Eco city planted 100 new trees! 🌳"));
        return btn;
    }
}
