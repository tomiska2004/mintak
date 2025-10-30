package Panels;

import javax.swing.*;
import java.awt.*;

public class FuturisticPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLACK);
        JLabel lbl = new JLabel("Futuristic City Console 🚀");
        lbl.setFont(new Font("Monospaced", Font.BOLD, 18));
        lbl.setForeground(Color.CYAN);
        panel.add(lbl);
        return panel;
    }
}
