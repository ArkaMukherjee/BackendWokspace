package decorator.pattern;

public class MashroomPizza extends DecoratorClass {
    public MashroomPizza(Pizza pizza) {
        super(pizza);
    }

    public void add() {
        super.add();
        System.out.println("Add Mushroom pizza");
    }
}
