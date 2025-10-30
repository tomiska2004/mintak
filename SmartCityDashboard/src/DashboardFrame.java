import Factory.CityFactory;
import Factory.EcoCityFactory;
import Factory.FuturisticCityFactory;
import ModernCity.CityDataProvider;
import Factory.ModernCityFactory;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private CityFactory factory;

    public DashboardFrame() {
        setTitle("Smart City Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Select City");
        bar.add(menu);
        setJMenuBar(bar);

        JMenuItem modern = new JMenuItem("Modern City");
        JMenuItem eco = new JMenuItem("Eco City");
        JMenuItem futuristic = new JMenuItem("Futuristic City");

        modern.addActionListener(e -> setFactory(new ModernCityFactory()));
        eco.addActionListener(e -> setFactory(new EcoCityFactory()));
        futuristic.addActionListener(e -> setFactory(new FuturisticCityFactory()));

        menu.add(modern);
        menu.add(eco);
        menu.add(futuristic);

        setFactory(new ModernCityFactory());
        setVisible(true);
    }

    private void setFactory(CityFactory factory) {
        this.factory = factory;
        getContentPane().removeAll();

        CityDataProvider data = factory.createData();
        add(factory.createPanel().create(), BorderLayout.NORTH);
        add(factory.createChart().create(), BorderLayout.CENTER);
        add(factory.createButton().create(), BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardFrame::new);
    }
}
