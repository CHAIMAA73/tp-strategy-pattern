package ma.enset.strategy;

public class StrategyImpl2 implements Strategy {
    @Override
    public void operationStrategy() {
        System.out.println("====================================");
        System.out.println("Application de la Stratégie 2");
        System.out.println("====================================");
    }
}