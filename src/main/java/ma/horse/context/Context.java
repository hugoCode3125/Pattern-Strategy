package ma.horse.context;

import ma.horse.strategy.DefaultStrategyImpl;
import ma.horse.strategy.Strategy;
import ma.horse.strategy.StrategyImpl2;

public class Context {

    private Strategy strategy = new StrategyImpl2();

    public void effectuerOperation (){
        System.out.println("************************");
        strategy.operation();
        System.out.println("************************");
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}
