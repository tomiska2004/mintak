package Button;

import javax.swing.*;
import java.awt.*;

public class FuturisticButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Quantum Update");
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.CYAN);
        btn.setFont(new Font("Monospaced", Font.BOLD, 14));
        btn.addActionListener(e -> JOptionPane.showMessageDialog(null, "Futuristic city activated warp grid! 🚀"));
        return btn;
    }
}
