# TP 2 JMS : Spring + ActiveMQ externe

Lancer ActiveMQ :
```
docker run -d --name activemq -p 61616:61616 -p 8161:8161 apache/activemq-classic:latest
```
Console : http://localhost:8161/admin (admin / admin)

Puis exécuter `TpJmsApplication` (port 8081).

## Tests

Commande valide :
```
Invoke-RestMethod -Method Post -Uri http://localhost:8081/api/commandes -ContentType "application/json" -Body '{"id":"CMD-001","client":"Alice","montant":99.90}'
```
```
➡  Envoi sur la queue jms.command : Commande[id=CMD-001, client=Alice, montant=99.90]
⬅  Commande reçue : Commande[id=CMD-001, client=Alice, montant=99.90]
✅ Commande CMD-001 traitée pour Alice
```

Commande avec erreur (montant négatif) :
```
Invoke-RestMethod -Method Post -Uri http://localhost:8081/api/commandes -ContentType "application/json" -Body '{"id":"CMD-ERR","client":"Bob","montant":-5}'
```
Le message est reçu 7 fois (1 + 6 relivraisons) puis il passe dans `ActiveMQ.DLQ` (visible dans la console).

Notification (topic) :
```
Invoke-RestMethod -Method Post -Uri "http://localhost:8081/api/notifications?message=Promo%20du%20jour"
```
```
📧 [Abonné Email] a reçu : Promo du jour
📱 [Abonné SMS] a reçu : Promo du jour
```
Les deux abonnés reçoivent le message (topic), alors que pour la queue un seul consommateur reçoit la commande.

Remarque : j'ai enlevé le deuxième listener `recevoirCommande(Message message)` car il écoute la même
queue et récupère une partie des commandes, donc le test du montant négatif ne marchait pas toujours.
