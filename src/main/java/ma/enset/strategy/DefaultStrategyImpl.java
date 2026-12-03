package ma.enset.strategy;

public class DefaultStrategyImpl implements Strategy {
    @Override
    public void operationStrategy() {
        System.out.println("....................................");
        System.out.println("Application de la Stratégie par défaut");
        System.out.println("....................................");
    }
}