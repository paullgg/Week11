package Week11;

public class Rice extends Crop implements Transportable {

    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 4000;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 1200000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 2.5;
    }

    @Override
    public String getTransportMethod() {
        return "Tractor / Mini Truck (Terai Roads)";
    }
}
