package Panels;

import javax.swing.*;
import java.awt.*;

public class ModernPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        JLabel lbl = new JLabel("Modern City Overview 🏙️");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(lbl);
        return panel;
    }
}
