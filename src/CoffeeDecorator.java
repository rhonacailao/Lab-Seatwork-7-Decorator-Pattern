public interface CoffeeDecorator extends Coffee {
    Coffee getWrappedCoffee(Coffee wrappedCoffee);
}
