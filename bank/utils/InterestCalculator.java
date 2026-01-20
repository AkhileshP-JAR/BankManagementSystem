package bank.utils;

public class InterestCalculator {
    private static final double INTEREST_RATE = 0.03;

    public static double calculateMonthlyInterest(double balance) {
        return balance * INTEREST_RATE / 12;
    }
}
