package Factory;

import Button.CityButton;
import Button.FuturisticButton;
import Chart.CityChart;
import Chart.FuturisticChart;
import FuturisticCity.FuturisticDataProvider;
import ModernCity.CityDataProvider;
import Panels.CityPanel;
import Panels.FuturisticPanel;

public class FuturisticCityFactory implements CityFactory {
    public CityButton createButton() { return new FuturisticButton(); }
    public CityPanel createPanel() { return new FuturisticPanel(); }
    public CityChart createChart() {
        FuturisticDataProvider futuristicDataProvider = new FuturisticDataProvider();
        return new FuturisticChart(futuristicDataProvider);
    }
    public CityDataProvider createData() { return new FuturisticDataProvider(); }
}
