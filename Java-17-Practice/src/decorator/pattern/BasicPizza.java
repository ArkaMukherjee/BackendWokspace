package decorator.pattern;

public class BasicPizza implements Pizza {
    @Override
    public void add() {
        System.out.println("Basic Pizza");
    }
}
