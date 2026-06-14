package decorator.pattern;

public class DecoratorPatternTest {
    public static void main(String[] args) {
        Pizza pizza = new MashroomPizza(new BasicPizza());
        pizza.add();
    }
}
