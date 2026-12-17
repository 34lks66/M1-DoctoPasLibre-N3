# M1-DoctoPasLibre-N3

## Interface JavaFX

Le projet utilise Java 21 et JavaFX. Pour lancer l'application depuis la racine du dépôt :

```shell
mvn javafx:run
```

Les données sont conservées en mémoire et sont réinitialisées à chaque lancement.
Un compte patient de démonstration est disponible :

- E-mail : `alice@doctopaslibre.fr`
- Mot de passe : `demo123`

Un médecin vérifié, ses spécialités et des créneaux pour le lendemain sont également
initialisés. Vous pouvez aussi créer un compte patient ou médecin depuis l'écran d'accueil.

## Périmètre et limites

- La recherche porte sur le nom, le prénom et la ville.
- Le justificatif est choisi dans l'interface, mais le modèle ne conserve que son chemin,
  pas le contenu du fichier.
- Le modèle ne possède pas encore de catalogue partagé de spécialités ni d'opération métier
  unique de création de créneau avec validation des conflits. La coordination en mémoire
  correspondante est assurée par `service.AppSession`.
- La validation ou le refus d'un justificatif par un modérateur n'est pas proposé dans
  l'interface utilisateur.