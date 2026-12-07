abstract class  CoffeeDecorator implements Coffee {
    protected Coffee wrappedCoffee;
    public CoffeeDecorator(Coffee decoratedCoffee) {
        this.wrappedCoffee = decoratedCoffee;
    }
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}
