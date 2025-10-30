package Factory;

import Button.CityButton;
import Chart.CityChart;
import ModernCity.CityDataProvider;
import Panels.CityPanel;

public interface CityFactory {
    CityButton createButton();
    CityPanel createPanel();
    CityChart createChart();
    CityDataProvider createData();
}
