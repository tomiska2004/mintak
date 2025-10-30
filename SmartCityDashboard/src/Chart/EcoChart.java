package Chart;

import ModernCity.CityDataProvider;

import javax.swing.*;
import java.awt.*;

public class EcoChart extends JPanel implements CityChart {
    private final CityDataProvider data;
    private final Timer timer;

    public EcoChart(CityDataProvider data) {
        this.data = data;
        this.timer = new Timer(1000, e -> {
            data.simulateTick();
            repaint();
        });
        this.timer.start();
    }

    public JPanel create() { return this; }

    public void updateData() {
        data.simulateTick();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(new Color(220, 255, 220));
        g.setColor(Color.DARK_GRAY);
        g.drawString("Population: " + data.getPopulation(), 20, 40);
        g.drawString("Pollution: " + data.getPollution(), 20, 60);
        g.drawString("Energy Usage: " + data.getEnergyUsage(), 20, 80);
    }
}
