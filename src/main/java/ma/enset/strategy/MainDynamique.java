package ma.enset.strategy;

import java.util.Scanner;

public class MainDynamique {
    public static void main(String[] args) {
        Context context = new Context();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nNom de la stratégie (ex : StrategyImpl2) ou 'exit' pour quitter : ");
            String nom = scanner.nextLine().trim();

            if (nom.equalsIgnoreCase("exit")) {
                System.out.println("Fin du programme.");
                break;
            }

            try {
                Class<?> c = Class.forName("ma.enset.strategy." + nom);
                Strategy strategy = (Strategy) c.getDeclaredConstructor().newInstance();
                context.setStrategy(strategy);
                context.effectuerOperation();
            } catch (ClassNotFoundException e) {
                System.out.println("Stratégie introuvable : " + nom);
            } catch (ClassCastException e) {
                System.out.println(nom + " n'implémente pas l'interface Strategy");
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        scanner.close();
    }
}