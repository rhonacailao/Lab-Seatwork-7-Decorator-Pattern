public class Brewtiful {
    public static void main(String[] args){
        System.out.println("First Order of the Day");
        Coffee coffeeOrder1 = new Espresso();
        System.out.println("Order: " + coffeeOrder1.getDescription());
        System.out.println("Price: ₱" + coffeeOrder1.getCost());

        System.out.println("\nSecond Order of the Day");
        Coffee coffeeOrder2 = new Espresso();
        coffeeOrder2 = new CaramelSyrup(coffeeOrder2);
        coffeeOrder2 = new Milk(coffeeOrder2);
        coffeeOrder2 = new Sugar(coffeeOrder2);
        coffeeOrder2 = new WhippedCream(coffeeOrder2);
        System.out.println("Order: " + coffeeOrder2.getDescription());
        System.out.println("Price: ₱" + coffeeOrder2.getCost());
    }
}
