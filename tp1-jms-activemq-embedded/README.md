# TP 1 JMS : Spring + ActiveMQ Artemis embarqué

Projet `messaging-jms`. Le producteur (`MessagingJmsApplication`) envoie un objet `Email` dans la queue
`mailbox` avec `JmsTemplate`, et le consommateur (`Receiver`) le reçoit avec `@JmsListener`.
Le broker Artemis est embarqué (`spring.artemis.mode=embedded`).

Lancement : exécuter la classe `MessagingJmsApplication`.

Résultat :
```
*** Envoi du message
*** Message envoyé
---- message reçu: <Email(to=info@example.com, body=Hello from Spring JMS Artemis)>
```

Remarque : pour Lombok j'ai utilisé `<optional>true</optional>` + `annotationProcessorPaths`, le scope
`annotationProcessor` n'est pas accepté par Maven.
