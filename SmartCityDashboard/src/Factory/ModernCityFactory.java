package Factory;

import Button.CityButton;
import Button.ModernButton;
import Chart.CityChart;
import Chart.ModernChart;
import ModernCity.CityDataProvider;
import ModernCity.ModernDataProvider;
import Panels.CityPanel;
import Panels.ModernPanel;

public class ModernCityFactory implements CityFactory {
    public CityButton createButton() { return new ModernButton(); }
    public CityPanel createPanel() { return new ModernPanel(); }
    public CityChart createChart() {
        ModernDataProvider modernDataProvider=new ModernDataProvider();
        return new ModernChart(modernDataProvider);
    }
    public CityDataProvider createData() { return new ModernDataProvider(); }
}
