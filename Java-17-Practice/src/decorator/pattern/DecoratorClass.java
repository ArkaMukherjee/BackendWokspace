package decorator.pattern;

public class DecoratorClass implements Pizza {

    Pizza pizza;

    public DecoratorClass(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public void add() {
        this.pizza.add();
    }
}
