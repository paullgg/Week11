package Week11;


public class Maize extends Crop implements Transportable {

    public Maize(double landArea) {
        super("Maize", "Summer", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 2500;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 350000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 3.0;
    }

    @Override
    public String getTransportMethod() {
        return "Mule / Human Carry (Hill Areas)";
    }
}
