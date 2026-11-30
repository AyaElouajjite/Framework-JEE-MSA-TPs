# TP Synthèse chapitre 2 : application bank-app avec Spring Cloud

Modules :
- config-service (8888) : Spring Cloud Config Server
- discovery-service (8761) : Eureka Server
- gateway-service (9999) : Spring Cloud Gateway
- customer-service (8084) : gestion des clients
- account-service (8083) : gestion des comptes, appelle customer-service avec OpenFeign + Resilience4J

Les fichiers de configuration sont dans le dossier `config-repo` (copie du dépôt `mas-bank-config`).
Par défaut le config server utilise https://github.com/jeouit/mas-bank-config.git, on peut changer
avec la variable `CONFIG_REPO_URI`.

Ordre de démarrage : config-service, discovery-service, gateway-service, customer-service, account-service.

## Tests

- http://localhost:8888/account-service/default : configuration récupérée depuis GitHub
- http://localhost:8761 : GATEWAY-SERVICE, CUSTOMER-SERVICE et ACCOUNT-SERVICE sont enregistrés
- http://localhost:8084/customers : les 2 clients (Mohammadi Imane, Ismaili Aymane)
- http://localhost:8083/api/accounts : 2 comptes par client (CURRENT_ACCOUNT et SAVING_ACCOUNT)
- http://localhost:8083/api/accounts/{id} : le compte avec son client récupéré par OpenFeign
- http://localhost:9999/CUSTOMER-SERVICE/customers/1 et http://localhost:9999/ACCOUNT-SERVICE/api/accounts/{id} : mêmes résultats via la gateway
- http://localhost:9999/CUSTOMER-SERVICE/configTest : Casablanca, MAD, Arabic
- Arrêt de customer-service puis appel de `/ACCOUNT-SERVICE/api/accounts/{id}` : le client affiché est
  "Source not available", c'est la fallbackMethod du circuit breaker
- Modification de customer-service.properties dans le dépôt de config, puis POST sur
  http://localhost:8084/actuator/refresh : `/configTest` affiche les nouvelles valeurs

Remarque : dans account-service j'ai ajouté `spring-boot-starter-webmvc` pour le RestController.
