# UPPA Mobility (L3 Projet — TOO)

Application Java de gestion de mobilité urbaine permettant la gestion des stations, des vélos classiques et électriques (`Bike`, `ElectricBike`), des locations (`Rental`), de la tarification interchangeable, de l'observation d'événements, de la journalisation et de la persistance des stations/vélos.

## Architecture du projet

Le code source est structuré en couches afin de séparer les règles métier des détails techniques :

- `src/Main.java` : point d'entrée de démonstration (initialisation ou reprise via `stationsscenario1.txt`, simulation de location/retour, calcul tarifaire, aperçu des stations).
- `src/mobility/domaine/` : entités (`Bike`, `ElectricBike`, `Station`, `User`, `Rental`), exceptions métier (`mobility_errors/`) et stratégies de tarification (`pricing_strategy/` : `PricingStrategy`, `FlatRatePricingStrategy`, `PerMinutePricingStrategy`).
- `src/mobility/application/` : orchestration des cas d'usage (`MobilityService`).
- `src/mobility/infrastructure/` :
  - `logging/` : journalisation (`EventLogger`, `FileEventLogger`).
  - `repository/` : persistance (`StationRepository`, `FileStationRepository`, `InMemoryStationRepository`, `StationSerializer`).
- `src/mobility/observer/` : suivi des événements (`RentalObserver`, `RentalAffichageObserver`, `RentalStatsObserver`).
- `src/mobility/test/` : suites de tests unitaires JUnit 5.

## Design patterns et principes mis en œuvre

- **Strategy** : `PricingStrategy` (`FlatRatePricingStrategy`, `PerMinutePricingStrategy`) pour faire varier le calcul du coût sans modifier `MobilityService`.
- **Template Method** : `Bike.canBeRented()` (`final`) délègue la règle spécifique à `canBeRentedSpecific()` (ex. seuil de batterie `>= 10 %` sur `ElectricBike`).
- **Observer** : notification des débuts et fins de location (`RentalAffichageObserver`, `RentalStatsObserver`) avec isolation des erreurs d'observateurs.
- **Repository & Injection de dépendances** : abstraction `StationRepository` (mémoire et fichier) et injection de `EventLogger` dans `MobilityService`.

## Compilation, exécution et tests

Les commandes ci-dessous supposent un JDK récent et, pour les tests en ligne de commande, un JAR JUnit 5 standalone (par exemple `lib/junit-platform-console-standalone.jar`).

### 1. Compiler le projet (hors tests)

**PowerShell (Windows)**

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
$sources = Get-ChildItem -Recurse -Filter *.java src | Where-Object { $_.FullName -notmatch "\\test\\" }
javac -encoding UTF-8 -d out $sources.FullName
```

**Linux / macOS / Git Bash**

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java" ! -path "src/mobility/test/*")
```

### 2. Exécuter la démonstration (`Main`)

```bash
java -cp out Main
```

> Les fichiers générés lors de l'exécution (`stationsscenario1.txt`, `mobility.log`) apparaissent à la racine du dépôt. Supprimez `stationsscenario1.txt` pour repartir sur l'état initial.

### 3. Compiler et lancer les tests JUnit 5

**PowerShell (Windows)**

```powershell
$junitJar = "lib\junit-platform-console-standalone.jar"
New-Item -ItemType Directory -Force -Path out-test | Out-Null
$tests = Get-ChildItem -Recurse -Filter *.java src\mobility\test
javac -encoding UTF-8 -cp "out;$junitJar" -d out-test $tests.FullName
java -jar $junitJar --class-path "out;out-test" --scan-class-path
```

**Linux / macOS / Git Bash**

```bash
JUNIT_JAR="lib/junit-platform-console-standalone.jar"
mkdir -p out-test
javac -encoding UTF-8 -cp "out:$JUNIT_JAR" -d out-test $(find src/mobility/test -name "*.java")
java -jar "$JUNIT_JAR" --class-path "out:out-test" --scan-class-path
```

Suites de tests présentes dans `src/mobility/test/` :

- `BikeTest`
- `ElectricBikeTest`
- `FileEventLoggerTest`
- `FileStationRepositoryTest`
- `InMemoryStationRepositoryTest`
- `MobilityServiceTest`
- `PricingStrategyTest`
- `StationSerializerTest`

## Périmètre et limites connues

- La persistance couvre les stations et les vélos (périmètre TP6) ; les locations actives, l'historique et les utilisateurs ne sont pas persistés.
- `MobilityService` conserve un constructeur sans argument couplé à `FileEventLogger("mobility.log")` en plus du constructeur avec injection.
- `StationSerializer` utilise un format texte délimité (`_`, `;`, `|`), sensible aux caractères spéciaux dans les identifiants ou noms.
- Le scénario de `Main` recharge et ré-enregistre `stationsscenario1.txt` : les vélos se déplacent progressivement d'une exécution à l'autre jusqu'à vider la station d'origine.

## Fichiers à ignorer (`.gitignore` conseillé)

```gitignore
out/
out-test/
*.log
stationsscenario1.txt
```