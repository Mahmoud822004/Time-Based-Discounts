package JFree;

public class DiscountManager {
    boolean isDiscountsSeason;
    IDiscountCalculator discountCalculator;

    public DiscountManager(boolean isDiscountsSeason, IDiscountCalculator discountCalculator) {
        this.isDiscountsSeason = isDiscountsSeason;
        this.discountCalculator = discountCalculator;
    }

    public double calculatePriceAfterDiscount(double price) {
        if (! isDiscountsSeason) {
            return price;
        }

        if (discountCalculator.isTheSpecialWeek())
            return price * .8;

        return price * (1 - discountCalculator.getDiscountPercentage() / 100.0);
    }
}
