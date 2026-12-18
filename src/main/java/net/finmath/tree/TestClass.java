package net.finmath.tree;

import net.finmath.stochastic.RandomVariable;
import net.finmath.tree.assetderivativevaluation.models.CoxRossRubinsteinModel;
import net.finmath.tree.assetderivativevaluation.models.dividends.ProportionalDividend;
import net.finmath.tree.assetderivativevaluation.products.AmericanNonPathDependent;
import net.finmath.tree.assetderivativevaluation.products.EuropeanNonPathDependent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class TestClass {

    @Test
    public void testAmericanCallExceedsEuropeanCallWithDividends() {
        // Market parameters
        double initialPrice = 100.0;
        double riskFreeRate = 0.05;
        double volatility = 0.20;
        double maturity = 3.0;
        double timeStep = 1.0;
        double strike = 90.0;

        // Case 1: Check control without dividends
        CoxRossRubinsteinModel modelNoDiv = new CoxRossRubinsteinModel(
                initialPrice, riskFreeRate, volatility, maturity, timeStep);

        EuropeanNonPathDependent euroCallNoDiv = new EuropeanNonPathDependent(maturity, s -> Math.max(s - strike, 0.0));
        AmericanNonPathDependent amerCallNoDiv = new AmericanNonPathDependent(maturity, s -> Math.max(s - strike, 0.0));

        double priceEuroNoDiv = euroCallNoDiv.getValue(modelNoDiv);
        double priceAmerNoDiv = amerCallNoDiv.getValue(modelNoDiv);

        System.out.println("TEST WITHOUT DIVIDENS\n");
        System.out.printf("European Call: %.5f%n", priceEuroNoDiv);
        System.out.printf("American Call: %.5f%n", priceAmerNoDiv);
        
        Assertions.assertEquals(priceEuroNoDiv, priceAmerNoDiv, 1e-9, 
                "Without dividends, European and American prices must coincide.");

        // Case 2: Check control with proportional dividend
        // Dividend with value of 20% payed at t = 2.0
        ProportionalDividend dividend = new ProportionalDividend(2.0, 0.20);
        CoxRossRubinsteinModel modelWithDiv = new CoxRossRubinsteinModel(initialPrice, riskFreeRate, volatility, maturity, timeStep, dividend);

        EuropeanNonPathDependent euroCallWithDiv = new EuropeanNonPathDependent(maturity, s -> Math.max(s - strike, 0.0));
        AmericanNonPathDependent amerCallWithDiv = new AmericanNonPathDependent(maturity, s -> Math.max(s - strike, 0.0));

        double priceEuroWithDiv = euroCallWithDiv.getValue(modelWithDiv);
        double priceAmerWithDiv = amerCallWithDiv.getValue(modelWithDiv);

        System.out.println("\nTEST WITH PROPORTIONAL DIVIDEND (20% to t=2.0)\n");
        System.out.printf("European Call with dividend: %.5f%n", priceEuroWithDiv);
        System.out.printf("American Call with dividend: %.5f%n", priceAmerWithDiv);
        System.out.printf("Early excercize reward: %.5f%n", (priceAmerWithDiv - priceEuroWithDiv));

        Assertions.assertTrue(priceAmerWithDiv > priceEuroWithDiv + 1e-5,
                "In presence of a relevant dividend, the American Call must be worth strictly more than the European Call.");
    }
}
