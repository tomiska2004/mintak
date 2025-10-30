package Panels;

import javax.swing.*;
import java.awt.*;

public class EcoPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(200, 255, 200));
        JLabel lbl = new JLabel("Eco City Dashboard 🌿");
        lbl.setFont(new Font("Serif", Font.BOLD, 18));
        panel.add(lbl);
        return panel;
    }
}
