public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Sữa";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 5000;
    }
}
