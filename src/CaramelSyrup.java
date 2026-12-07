public class CaramelSyrup implements CoffeeDecorator{
    private final Coffee wrappedCoffee;

    public CaramelSyrup(Coffee wrappedCoffee) {
        super();
        this.wrappedCoffee = wrappedCoffee;
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription() + ", Caramel Syrup";
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost() + 0.5;
    }

    public Coffee getWrappedCoffee(Coffee wrappedCoffee){
        return wrappedCoffee;
    }
}
