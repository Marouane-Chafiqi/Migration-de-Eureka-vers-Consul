# TP 23 - Migration Eureka -> Consul (+ Docker Compose)

## Ce qui change par rapport à Eureka
| Avant (Eureka)                                   | Après (Consul)                                        |
|--------------------------------------------------|-------------------------------------------------------|
| projet eureka-server                             | supprimé : Consul (agent) le remplace                 |
| spring-cloud-starter-netflix-eureka-client       | spring-cloud-starter-consul-discovery                 |
| eureka.client.service-url.defaultZone            | spring.cloud.consul.host / port (8500)                |
| dashboard http://localhost:8761                  | UI Consul http://localhost:8500                       |
| pas de health check                              | health check HTTP -> spring-boot-starter-actuator     |

Noms de services en minuscules (service-client, service-car) : Consul est sensible à la casse
pour la résolution, et c'est plus sûr pour les URLs de la Gateway.

## A) Mode local (sans Docker)
1. Lancer Consul :  consul agent -dev      (UI : http://localhost:8500)
2. MySQL local sur 3306 (root, mot de passe vide)
3. Dans chaque dossier (service-client, service-car, gateway) :  mvn spring-boot:run
4. Vérifier dans Consul > Services : service-client, service-car, gateway (en vert)

## B) Mode Docker Compose
    docker compose up --build
(attendre 1-2 min la première fois). Pour arrêter : docker compose down

## Tests (Gateway sur 8888)
POST http://localhost:8888/service-client/api/clients   {"nom":"Salma","age":22}
GET  http://localhost:8888/service-client/api/clients
POST http://localhost:8888/service-car/api/cars         {"marque":"Toyota","modele":"Yaris","clientId":1}
GET  http://localhost:8888/service-car/api/cars
