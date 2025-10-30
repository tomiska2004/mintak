package EcoCity;

import ModernCity.CityDataProvider;

public class EcoDataProvider implements CityDataProvider {
    private int population = 600_000;
    private int pollution = 30;
    private int energy = 65;

    public int getPopulation() { return population; }
    public int getPollution() { return pollution; }
    public int getEnergyUsage() { return energy; }

    public void simulateTick() {
        population += (int)(Math.random() * 500 - 250);
        pollution += (int)(Math.random() * 2 - 2);
        energy += (int)(Math.random() * 3 - 1);
    }
}
