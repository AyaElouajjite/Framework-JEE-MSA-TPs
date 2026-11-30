# TP Spring Batch

Le job `clientJob` contient 3 steps :
1. `importClienStep` : lecture de `clients.csv`, passage du nom et prénom en majuscules, insertion dans la table CLIENTS (H2)
2. `statisticsStep` : calcul du nombre total de clients
3. `pdfReportStep` : génération du fichier `rapport-clients.pdf`

Lancement : exécuter `SpringBatchTpApplication`.

Résultat dans la console :
```
Executing step: [importClienStep]
Executing step: [statisticsStep]
Nombre total clients : 3
Executing step: [pdfReportStep]
Rapport PDF généré.
Job: [SimpleJob: [name=clientJob]] completed ... status: [COMPLETED]
```

Vérification dans la console H2 (http://localhost:8080/h2-console, URL `jdbc:h2:mem:testdb`, user `sa`) :
`SELECT * FROM CLIENTS` affiche MOHAMMED, RACHID et NOUR. Les exécutions du job sont dans les tables
`BATCH_JOB_EXECUTION` et `BATCH_STEP_EXECUTION`.

Problèmes rencontrés :
- La classe `Writer` donnait l'erreur "A bean with that name has already been defined" car le bean de
  la classe et la méthode `writer()` ont le même nom. Je l'ai renommée `BatchWriter`.
- Avec `@EnableBatchProcessing` le job ne se lançait pas au démarrage, je l'ai enlevé de `BatchConfig`.
