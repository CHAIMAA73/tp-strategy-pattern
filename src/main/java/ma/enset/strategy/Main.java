package ma.enset.strategy;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();

        System.out.println("=== Stratégie par défaut ===");
        context.effectuerOperation();

        System.out.println("\n=== Changement vers la Stratégie 2 ===");
        context.setStrategy(new StrategyImpl2());
        context.effectuerOperation();

        System.out.println("\n=== Changement vers la Stratégie 3 ===");
        context.setStrategy(new StrategyImpl3());
        context.effectuerOperation();

        System.out.println("\n=== Retour à la Stratégie 1 ===");
        context.setStrategy(new StrategyImpl1());
        context.effectuerOperation();
    }
}