
class RecyclableWasteProcessor extends WasteProcessor {

    private double qualityScore;

    public RecyclableWasteProcessor(String id, String type,
                                    double weight, double quality) {
        super(id, type, weight);
        setQuality(quality);
    }

    public double getQuality() {
        return qualityScore;
    }

    private void setQuality(double quality) {
        if (quality < 0 || quality > 100) {
            throw new IllegalArgumentException(
                "Quality must be between 0 and 100!"
            );
        }
        this.qualityScore = quality;
    }

    protected boolean checkQ() {
        return qualityScore >= 50;
    }

    protected double baseReward() {
        return getWeight() * 10 * (qualityScore / 100);
    }

    @Override
    public double process() {

        if (!validWaste()) {
            throw new IllegalArgumentException("Waste type not accepted!");
        }

        if (!checkQ()) {
            throw new IllegalArgumentException("Waste quality is too low!");
        }

        return baseReward();
    }
}
