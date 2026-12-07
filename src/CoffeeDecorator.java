abstract class  CoffeeDecorator implements Coffee {
    protected Coffee wrappedCoffee;
    public CoffeeDecorator(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}
