package ModernCity;

public class ModernDataProvider implements CityDataProvider {
    private int population = 800_000;
    private int pollution = 50;
    private int energy = 75;

    public int getPopulation() { return population; }
    public int getPollution() { return pollution; }
    public int getEnergyUsage() { return energy; }

    public void simulateTick() {
        population += (int)(Math.random() * 1000 - 500);
        pollution += (int)(Math.random() * 2 - 1);
        energy += (int)(Math.random() * 3 - 2);
    }
}
