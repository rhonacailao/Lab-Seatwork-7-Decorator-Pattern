public class Sugar implements CoffeeDecorator {
    private final Coffee wrappedCoffee;
    public Sugar(Coffee wrappedCoffee) {
        super();
        this.wrappedCoffee = wrappedCoffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription() + ", Sugar";
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost() + 10.00;
    }

    @Override
    public Coffee getWrappedCoffee(Coffee wrappedCoffee) {
        return wrappedCoffee;
    }
}
