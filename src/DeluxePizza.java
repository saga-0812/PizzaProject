public class DeluxePizza extends Pizza{
    @Override
    public void addExtraCheese() {}

    @Override
    public void addExtraToppings() {}

    public DeluxePizza(Boolean veg) {
        super(veg);
        super.addExtraCheese();
        super.addExtraToppings();

    }
}
