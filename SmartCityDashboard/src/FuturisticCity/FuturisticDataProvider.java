package FuturisticCity;

import ModernCity.CityDataProvider;

public class FuturisticDataProvider implements CityDataProvider {
    private int population = 1_000_000;
    private int pollution = 20;
    private int energy = 90;

    public int getPopulation() { return population; }
    public int getPollution() { return pollution; }
    public int getEnergyUsage() { return energy; }

    public void simulateTick() {
        population += (int)(Math.random() * 1500 - 750);
        pollution += (int)(Math.random() * 3 - 1);
        energy += (int)(Math.random() * 5 - 2);
    }
}
