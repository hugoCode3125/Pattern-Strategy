package ma.horse;

import ma.horse.context.Context;
import ma.horse.strategy.StrategyImpl2;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        context.setStrategy(new StrategyImpl2());
        context.effectuerOperation();
    }
}