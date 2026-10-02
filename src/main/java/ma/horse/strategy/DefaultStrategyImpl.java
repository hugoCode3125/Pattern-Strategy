package ma.horse.strategy;

public class DefaultStrategyImpl implements Strategy {
    @Override
    public void operation() {
        System.out.println("Default StrategyImplementation");
    }
}
