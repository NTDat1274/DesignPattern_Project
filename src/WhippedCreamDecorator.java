public class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Kem tươi";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 8000;
    }
}
