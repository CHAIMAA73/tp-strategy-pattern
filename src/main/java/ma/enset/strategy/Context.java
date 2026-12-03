package ma.enset.strategy;

public class Context {
    private Strategy strategy;

    public Context() {
        // Stratégie par défaut
        this.strategy = new DefaultStrategyImpl();
    }

    public Context(Strategy strategy) {
        this.strategy = strategy;
    }

    public void effectuerOperation() {
        System.out.println("---> Début de l'opération");
        strategy.operationStrategy();
        System.out.println("---> Fin de l'opération");
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}