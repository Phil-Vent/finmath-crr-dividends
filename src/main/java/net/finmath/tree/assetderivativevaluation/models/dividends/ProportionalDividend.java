package net.finmath.tree.assetderivativevaluation.models.dividends;


public class ProportionalDividend implements MultiplicativeDividendModel, DividendEvent {
    private final double dividendTime;
    private final double delta;

    public ProportionalDividend(double dividendTime, double delta) {
        this.dividendTime = dividendTime;
        this.delta = delta;
    }

    @Override
    public double getTime() {
        return dividendTime;
    }

    public double getDelta() {
        return delta;
    }

    @Override
    public double getCumulativeDividendFactor(double time) {
        if (time >= dividendTime - 1e-11) {
            return 1.0 - delta;
        }
        return 1.0;
    }

    @Override
    public double getForwardDividendFactor(double time1, double time2) {
        double factor1 = getCumulativeDividendFactor(time1);
        double factor2 = getCumulativeDividendFactor(time2);
        return factor2 / factor1;
    }
}
