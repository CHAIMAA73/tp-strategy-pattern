# Activité Pratique N°1 – Pattern Strategy

**Réalisé par :** Chaimaa Zandar – GLSID3, ENSET Mohammedia
**Encadrant :** Pr. Mohamed YOUSSFI
**Vidéo de référence :** [Design Pattern Strategy – YouTube](https://www.youtube.com/watch?v=z_Q20_gWqXw)

---

## 1. Objectif

Mettre en œuvre le design pattern **Strategy** en Java : définir une famille d'algorithmes, encapsuler chacun dans une classe et les rendre interchangeables au moment de l'exécution, sans modifier le code de la classe qui les utilise.

## 2. Présentation du pattern Strategy

Le pattern **Strategy** est un pattern **comportemental** du GoF. Il permet :
- de séparer un comportement (algorithme) de la classe qui l'utilise ;
- de changer ce comportement dynamiquement à l'exécution ;
- de respecter le principe **Open/Closed** : on ajoute une nouvelle stratégie sans modifier le code existant ;
- de remplacer les structures conditionnelles (`if/else`, `switch`) par du polymorphisme.

**Participants :**
| Participant | Rôle | Dans le projet |
|---|---|---|
| Strategy | Interface commune à tous les algorithmes | `Strategy` |
| ConcreteStrategy | Implémentations concrètes de l'algorithme | `DefaultStrategyImpl`, `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3`, `StrategyImpl4` |
| Context | Utilise une stratégie et lui délègue le traitement | `Context` |

## 3. Diagramme de classes

```mermaid
classDiagram
    class Strategy {
        <<interface>>
        +operationStrategy() void
    }
    class DefaultStrategyImpl {
        +operationStrategy() void
    }
    class StrategyImpl1 {
        +operationStrategy() void
    }
    class StrategyImpl2 {
        +operationStrategy() void
    }
    class StrategyImpl3 {
        +operationStrategy() void
    }
    class StrategyImpl4 {
        +operationStrategy() void
    }
    class Context {
        -Strategy strategy
        +Context()
        +Context(Strategy strategy)
        +effectuerOperation() void
        +getStrategy() Strategy
        +setStrategy(Strategy strategy) void
    }
    Strategy <|.. DefaultStrategyImpl
    Strategy <|.. StrategyImpl1
    Strategy <|.. StrategyImpl2
    Strategy <|.. StrategyImpl3
    Strategy <|.. StrategyImpl4
    Context o--> Strategy
```

## 4. Structure du projet

```
tp-strategy-pattern
├── captures
│   ├── test-main.png
│   └── test-dynamique.png
├── src/main/java/ma/enset/strategy
│   ├── Strategy.java
│   ├── DefaultStrategyImpl.java
│   ├── StrategyImpl1.java
│   ├── StrategyImpl2.java
│   ├── StrategyImpl3.java
│   ├── StrategyImpl4.java
│   ├── Context.java
│   ├── Main.java
│   └── MainDynamique.java
├── pom.xml
└── README.md
```

## 5. Implémentation

### 5.1 Interface `Strategy`
```java
public interface Strategy {
    void operationStrategy();
}
```
Elle définit l'opération commune que chaque stratégie doit implémenter.

### 5.2 Stratégies concrètes
Chaque classe implémente `operationStrategy()` avec son propre comportement. `DefaultStrategyImpl` représente la stratégie utilisée par défaut :
```java
public class DefaultStrategyImpl implements Strategy {
    @Override
    public void operationStrategy() {
        System.out.println("....................................");
        System.out.println("Application de la Stratégie par défaut");
        System.out.println("....................................");
    }
}
```
Les classes `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3` et `StrategyImpl4` suivent le même principe avec un affichage différent.

### 5.3 Classe `Context`
```java
public class Context {
    private Strategy strategy;

    public Context() { this.strategy = new DefaultStrategyImpl(); }
    public Context(Strategy strategy) { this.strategy = strategy; }

    public void effectuerOperation() {
        System.out.println("---> Début de l'opération");
        strategy.operationStrategy();
        System.out.println("---> Fin de l'opération");
    }

    public Strategy getStrategy() { return strategy; }
    public void setStrategy(Strategy strategy) { this.strategy = strategy; }
}
```
Le `Context` ne connaît que l'interface `Strategy` : il est **faiblement couplé** aux implémentations. Par défaut, il utilise `DefaultStrategyImpl`, et la méthode `setStrategy()` permet de changer de stratégie à l'exécution.

## 6. Tests

### 6.1 Changement de stratégie à l'exécution (`Main`)
Le même objet `Context` exécute d'abord la stratégie par défaut (`DefaultStrategyImpl`), puis les stratégies 2, 3 et 1 grâce à `setStrategy()`.

![Test Main](captures/test-main.png)

*Figure 1 : Changement de stratégie à l'exécution dans la classe Main*

### 6.2 Choix dynamique de la stratégie au clavier (`MainDynamique`)
L'utilisateur saisit le nom de la classe ; elle est chargée par réflexion avec `Class.forName()` puis instanciée :
```java
Class<?> c = Class.forName("ma.enset.strategy." + nom);
Strategy strategy = (Strategy) c.getDeclaredConstructor().newInstance();
context.setStrategy(strategy);
context.effectuerOperation();
```
La classe `StrategyImpl4` a été ajoutée **sans modifier** ni `Context` ni `MainDynamique`, et elle est directement utilisable. Une classe inexistante est gérée par un message d'erreur.

![Test dynamique](captures/test-dynamique.png)

*Figure 2 : Choix dynamique de la stratégie au clavier avec Class.forName()*

## 7. Conclusion

Ce TP a permis de mettre en pratique le pattern **Strategy** :
- les algorithmes sont encapsulés dans des classes séparées et interchangeables ;
- le `Context` dépend d'une abstraction et non d'implémentations concrètes, avec une stratégie par défaut (`DefaultStrategyImpl`) ;
- la stratégie peut être changée à l'exécution, et même chargée dynamiquement par réflexion ;
- l'ajout d'une nouvelle stratégie (`StrategyImpl4`) ne nécessite aucune modification du code existant, ce qui illustre le principe **Open/Closed**.