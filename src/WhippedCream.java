public class WhippedCream implements CoffeeDecorator {
    private final Coffee wrappedCoffee;
    public WhippedCream(Coffee wrappedCoffee) {
        super();
        this.wrappedCoffee = wrappedCoffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost() + 15.00;
    }

    @Override
    public Coffee getWrappedCoffee(Coffee wrappedCoffee) {
        return wrappedCoffee;
    }
}
