# TP 13 : Web Service SOAP avec JAX-WS et Spring Boot (`BanqueWS`)

> **Cours :** Architecture Microservices : Conception, Déploiement et Orchestration  
> **Auteur :** Moad Moussaoui

---

## 🎯 Objectifs du TP

1. Intégrer **Apache CXF (`cxf-spring-boot-starter-jaxws`)** dans une application **Spring Boot 3**.
2. Configurer une base de données en mémoire **H2** (`jdbc:h2:mem:testdb`) et sa console web (`/h2-console`).
3. Modéliser l'entité JPA + JAXB [`Compte`](src/main/java/com/example/demo/entities/Compte.java) (`@Entity`, `@XmlRootElement`, `@XmlAccessorType(XmlAccessType.FIELD)`).
4. Exposer les opérations SOAP CRUD dans [`CompteSoapService`](src/main/java/com/example/demo/ws/CompteSoapService.java) (`@WebService(serviceName = "BanqueWS")`) :
   - `getComptes()`
   - `getCompteById(id)`
   - `createCompte(solde, type)`
   - `deleteCompte(id)`
5. Publier le endpoint SOAP sur `/ws` via [`CxfConfig`](src/main/java/com/example/demo/config/CxfConfig.java) (`http://localhost:8082/services/ws?wsdl`).

---

## 📁 Structure du Projet

```text
Tp13-cours2/
├── pom.xml
├── docs/images/
│   ├── 01-wsdl-banquews-live.jpg
│   ├── 02-wizdler-banquews-operations.jpg
│   ├── 03-wizdler-createcompte-response.png
│   └── 04-h2-console-compte-live.png
└── src/
    ├── main/
    │   ├── java/com/example/demo/
    │   │   ├── DemoApplication.java
    │   │   ├── config/CxfConfig.java
    │   │   ├── entities/
    │   │   │   ├── Compte.java
    │   │   │   └── TypeCompte.java
    │   │   ├── repositories/CompteRepository.java
    │   │   └── ws/CompteSoapService.java
    │   └── resources/application.properties
    └── test/java/com/example/demo/
        └── CompteSoapServiceTest.java
```

---

## 📸 WSDL & Tests en Direct (Wizdler + H2 Console)

### 1. Contrat WSDL généré (`http://localhost:8082/services/ws?wsdl`)
![WSDL BanqueWS Live](docs/images/01-wsdl-banquews-live.jpg)

### 2. Opérations détectées dans Wizdler (`BanqueWS`)
![Wizdler BanqueWS Opérations](docs/images/02-wizdler-banquews-operations.jpg)

### 3. Appel `createCompte` et Réponse SOAP
![Wizdler createCompteResponse](docs/images/03-wizdler-createcompte-response.png)

### 4. Vérification en Base H2 (`SELECT * FROM COMPTE`)
![H2 Console COMPTE](docs/images/04-h2-console-compte-live.png)

---

## 🚀 Exécution & Tests

```bash
# 1. Compiler et exécuter les tests automatisés JUnit 5 + WSDL
mvn test

# 2. Démarrer l'application Spring Boot (port 8082)
mvn spring-boot:run
```

- **WSDL :** [http://localhost:8082/services/ws?wsdl](http://localhost:8082/services/ws?wsdl)
- **Console H2 :** [http://localhost:8082/h2-console](http://localhost:8082/h2-console) (`jdbc:h2:mem:testdb`, user `sa`)
