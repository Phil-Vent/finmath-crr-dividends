# Finmath CRR Model with Proportional Dividends

A Java financial mathematics project that extends a recombining binomial tree pricing library to account for discrete proportional dividends.

## Overview
Standard binomial tree models often assume non-dividend-paying stocks, which introduces pricing bias for long-dated options. This project introduces an object-oriented dividend framework and integrates it into the **Cox-Ross-Rubinstein (CRR)** model while preserving the recombining structure of the lattice.

## Key Features
* **Dividend Hierarchy:** Implements `DividendModel`, `DividendEvent`, `MultiplicativeDividendModel`, and the concrete `ProportionalDividend` class for single discrete dividend detachments.
* **Extended CRR Model:** Updates `CoxRossRubinsteinModel` with overloaded constructors (maintaining backward compatibility) to adjust spot prices at each lattice level without altering risk-neutral transition probabilities.
* **Numerical Verification:** Includes JUnit 5 tests (`Exercise3WorkingStudentTest`) confirming that:
  1. Without dividends, American and European Call option prices coincide.
  2. With a significant proportional dividend, the American Call price is strictly higher than the European Call price due to the early exercise premium.

## Tech Stack
* Java 17
* Maven
* finmath-lib
* JUnit 5
