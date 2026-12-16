# Pattern-Strategy

Implémentation du design pattern Strategy avec un contexte qui délègue une opération à une stratégie interchangeable.

## Fonctionnalités

- Interface `Strategy` avec la méthode `operation`.
- Quatre implémentations : `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3` et `DefaultStrategyImpl`.
- Classe `Context` qui détient une stratégie, la remplace via `setStrategy` et exécute `operation` depuis `effectuerOperation`.
- `Main` qui configure `StrategyImpl2` dans le contexte et lance l'opération.

## Stack technique

- Java 25
- Maven

## Architecture

Le package `ma.horse.strategy` contient l'interface et ses implémentations. Le package `ma.horse.context` contient `Context`, qui utilise par défaut `StrategyImpl2` et affiche le résultat entre deux lignes d'étoiles.

Le point d'entrée `ma.horse.Main` crée le contexte, remplace sa stratégie par `StrategyImpl2` et appelle `effectuerOperation`.

## Diagramme de classes

```mermaid
classDiagram
    class Strategy {
        <<interface>>
        +operation()
    }
    class StrategyImpl1 {
        +operation()
    }
    class StrategyImpl2 {
        +operation()
    }
    class StrategyImpl3 {
        +operation()
    }
    class DefaultStrategyImpl {
        +operation()
    }
    class Context {
        -Strategy strategy
        +effectuerOperation()
    }
    class Main {
        +main(args)
    }
    StrategyImpl1 ..|> Strategy
    StrategyImpl2 ..|> Strategy
    StrategyImpl3 ..|> Strategy
    DefaultStrategyImpl ..|> Strategy
    Context o-- Strategy
    Main ..> Context
    Main ..> StrategyImpl2
```

`Context` détient une `Strategy` et délègue l'opération à son implémentation courante. Les quatre classes `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3` et `DefaultStrategyImpl` fournissent chacune une version de `operation`.

## Installation et lancement

Prérequis : Java 25 et Maven.

Compiler le projet :

```bash
mvn compile
```

Exécuter la classe `ma.horse.Main` depuis l'IDE ou avec la commande :

```bash
mvn exec:java -Dexec.mainClass=ma.horse.Main
```

## Auteur

Hugues Ouedraogo, élève-ingénieur ENSET Mohammedia
