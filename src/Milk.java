public class Milk implements CoffeeDecorator {
    private final Coffee wrappedCoffee;
    public Milk(Coffee wrappedCoffee) {
        super();
        this.wrappedCoffee = wrappedCoffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost() + 25.00;
    }

    @Override
    public Coffee getWrappedCoffee(Coffee wrappedCoffee) {
        return wrappedCoffee;
    }
}
