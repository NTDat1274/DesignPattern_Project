public class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Cà phê đen";
    }

    @Override
    public double getCost() {
        return 15000;
    }
}
