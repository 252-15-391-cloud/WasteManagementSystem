
abstract class WasteProcessor {

    private String customerId;
    private String wasteType;
    private double weight;

    public WasteProcessor(String customerId, String wasteType, double weight) {
        this.customerId = customerId;
        this.wasteType = wasteType;
        setWeight(weight);
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getWasteType() {
        return wasteType;
    }

    public double getWeight() {
        return weight;
    }

    private void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive!");
        }
        this.weight = weight;
    }

    protected boolean validWaste() {
        return wasteType.equalsIgnoreCase("Plastic")
                || wasteType.equalsIgnoreCase("Aluminum");
    }

    public abstract double process();
}
