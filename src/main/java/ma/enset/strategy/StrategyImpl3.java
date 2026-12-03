package ma.enset.strategy;

public class StrategyImpl3 implements Strategy {
    @Override
    public void operationStrategy() {
        System.out.println("------------------------------------");
        System.out.println("Application de la Stratégie 3");
        System.out.println("------------------------------------");
    }
}