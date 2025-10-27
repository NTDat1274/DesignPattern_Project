public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription() + ", Đường";
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost() + 2000;
    }
}
