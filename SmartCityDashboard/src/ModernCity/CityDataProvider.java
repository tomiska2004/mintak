package ModernCity;

public interface CityDataProvider {
    int getPopulation();
    int getPollution();
    int getEnergyUsage();
    void simulateTick();
}
