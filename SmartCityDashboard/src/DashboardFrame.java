import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// --- Abstract Products ---
interface CityButton {
    JButton create();
}

interface CityPanel {
    JPanel create();
}

interface CityIcon {
    JLabel create();
}

// --- Abstract Factory ---
interface CityFactory {
    CityButton createButton();
    CityPanel createPanel();
    CityIcon createIcon();
}

// --- Concrete Products (Modern) ---
class ModernButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Modern Control");
        btn.setBackground(Color.LIGHT_GRAY);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        return btn;
    }
}

class ModernPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.add(new JLabel("Modern City Data"));
        return panel;
    }
}

class ModernIcon implements CityIcon {
    public JLabel create() {
        JLabel lbl = new JLabel("🏙️");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 48));
        return lbl;
    }
}

// --- Concrete Products (Eco) ---
class EcoButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Eco Action");
        btn.setBackground(new Color(120, 200, 120));
        btn.setFont(new Font("Serif", Font.BOLD, 14));
        return btn;
    }
}

class EcoPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(200, 255, 200));
        panel.add(new JLabel("Eco City Data"));
        return panel;
    }
}

class EcoIcon implements CityIcon {
    public JLabel create() {
        JLabel lbl = new JLabel("🌿");
        lbl.setFont(new Font("Serif", Font.PLAIN, 48));
        return lbl;
    }
}

// --- Concrete Products (Futuristic) ---
class FuturisticButton implements CityButton {
    public JButton create() {
        JButton btn = new JButton("Futuristic Command");
        btn.setBackground(new Color(50, 50, 100));
        btn.setForeground(Color.CYAN);
        btn.setFont(new Font("Monospaced", Font.BOLD, 14));
        return btn;
    }
}

class FuturisticPanel implements CityPanel {
    public JPanel create() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLACK);
        panel.add(new JLabel("<html><font color='cyan'>Futuristic City Data</font></html>"));
        return panel;
    }
}

class FuturisticIcon implements CityIcon {
    public JLabel create() {
        JLabel lbl = new JLabel("🚀");
        lbl.setFont(new Font("Monospaced", Font.PLAIN, 48));
        lbl.setForeground(Color.CYAN);
        return lbl;
    }
}

// --- Concrete Factories ---
class ModernCityFactory implements CityFactory {
    public CityButton createButton() { return new ModernButton(); }
    public CityPanel createPanel() { return new ModernPanel(); }
    public CityIcon createIcon() { return new ModernIcon(); }
}

class EcoCityFactory implements CityFactory {
    public CityButton createButton() { return new EcoButton(); }
    public CityPanel createPanel() { return new EcoPanel(); }
    public CityIcon createIcon() { return new EcoIcon(); }
}

class FuturisticCityFactory implements CityFactory {
    public CityButton createButton() { return new FuturisticButton(); }
    public CityPanel createPanel() { return new FuturisticPanel(); }
    public CityIcon createIcon() { return new FuturisticIcon(); }
}

// --- Main UI Frame ---
public class DashboardFrame extends JFrame {
    private CityFactory factory;

    public DashboardFrame() {
        setTitle("Smart City Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Select City");
        JMenuItem modern = new JMenuItem("Modern City");
        JMenuItem eco = new JMenuItem("Eco City");
        JMenuItem future = new JMenuItem("Futuristic City");

        modern.addActionListener(e -> switchFactory(new ModernCityFactory()));
        eco.addActionListener(e -> switchFactory(new EcoCityFactory()));
        future.addActionListener(e -> switchFactory(new FuturisticCityFactory()));

        menu.add(modern);
        menu.add(eco);
        menu.add(future);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Default view
        switchFactory(new ModernCityFactory());
        setVisible(true);
    }

    private void switchFactory(CityFactory factory) {
        this.factory = factory;
        getContentPane().removeAll();

        JPanel content = new JPanel(new BorderLayout());
        content.add(factory.createPanel().create(), BorderLayout.CENTER);
        content.add(factory.createButton().create(), BorderLayout.SOUTH);
        content.add(factory.createIcon().create(), BorderLayout.NORTH);

        setContentPane(content);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DashboardFrame::new);
    }
}
