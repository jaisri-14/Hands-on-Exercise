class Exercise7_FinancialForecasting {

    static int forecast(int amount, int years) {
        if (years == 0)
            return amount;
        return forecast(amount + 1000, years - 1);
    }

    public static void main(String[] args) {
        System.out.println("Future Value: " + forecast(10000, 5));
    }
}