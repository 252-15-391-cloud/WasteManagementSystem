
class DepositRewardProcessor extends RecyclableWasteProcessor {

    private double depositRate;
    private double walletBalance;
    private double totalReward;

    public DepositRewardProcessor(String id, String type,
                                  double weight, double quality,
                                  double rate) {

        super(id, type, weight,quality);
        setRate(rate);

        walletBalance = 0;
        totalReward = 0;
    }

    public double getRate() {
        return depositRate;
    }

    private void setRate(double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException(
                "Rate must be positive!"
            );
        }
        depositRate = rate;
    }

    public double getBalance() {
        return walletBalance;
    }

    public double getTotal() {
        return totalReward;
    }

    private void setBalance(double a) {
        walletBalance = a;
    }

    private void setTotal(double a) {
        totalReward = a;
    }

    public double getReward() {
        return baseReward() * depositRate;
    }

    // Method Overloading
    public double getReward(double bonus) {

        if (bonus < 0) {
            throw new IllegalArgumentException(
                "Bonus cannot be negative!"
            );
        }

        return getReward() + bonus;
    }

    // Method Overriding
    @Override
    public double process() {

        super.process();

        double r = getReward(0);

        addReward(r);

        return r;
    }

    public void addReward(double a) {

        if (a < 0) {
            throw new IllegalArgumentException(
                "Reward cannot be negative!"
            );
        }

        setBalance(walletBalance + a);
        setTotal(totalReward + a);
    }

    public void showReceipt() {

        System.out.println("\n===== RECEIPT =====");
        System.out.println("Customer ID: " + getCustomerId());
        System.out.println("Waste Type: " + getWasteType());
        System.out.println("Weight: " + getWeight());
        System.out.println("Quality: " + getQuality());
        System.out.println("Rate: " + getRate());
        System.out.println("Total Reward: " + getTotal());
        System.out.println("Wallet Balance: " + getBalance());
        System.out.println("===================");
    }
}
