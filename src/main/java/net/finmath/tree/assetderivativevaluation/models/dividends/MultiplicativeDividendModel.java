package net.finmath.tree.assetderivativevaluation.models.dividends;


public interface MultiplicativeDividendModel extends DividendModel {
    
    double getCumulativeDividendFactor(double time);

    double getForwardDividendFactor(double time1, double time2);
}
