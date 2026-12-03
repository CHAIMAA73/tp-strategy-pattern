package ma.enset.strategy;

public class StrategyImpl1 implements Strategy {
    @Override
    public void operationStrategy() {
        System.out.println("************************************");
        System.out.println("Application de la Stratégie 1");
        System.out.println("************************************");
    }
}