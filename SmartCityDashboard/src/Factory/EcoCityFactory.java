package Factory;

import Button.CityButton;
import Button.EcoButton;
import Chart.CityChart;
import Chart.EcoChart;
import EcoCity.EcoDataProvider;
import ModernCity.CityDataProvider;
import Panels.CityPanel;
import Panels.EcoPanel;

public class EcoCityFactory implements CityFactory {
    public CityButton createButton() { return new EcoButton(); }
    public CityPanel createPanel() { return new EcoPanel(); }
    public CityChart createChart() {
        EcoDataProvider ecoDataProvider = new EcoDataProvider();
        return new EcoChart(ecoDataProvider); }
    public CityDataProvider createData() { return new EcoDataProvider(); }
}
