# 📋 README - API REST de Monitoring de Serveurs

## 📖 Description du Projet

Cette API REST permet de gérer et monitorer un ensemble de serveurs via des opérations CRUD complètes. Le projet a été développé avec Spring Boot et utilise une base de données H2 en mémoire.

**Branche de développement :** `rest`

---

## ✨ Fonctionnalités Principales

### 🔧 Stack Technique

- **Spring Web** - Framework REST
- **Spring Data JPA** - Persistence des données
- **Lombok** - Réduction du code boilerplate
- **Spring Validation** - Validation des données
- **H2 Database** - Base de données en mémoire
- **Swagger/OpenAPI** - Documentation interactive

### 🗂️ Modèle de Données

**ServerEntity** comprend les attributs suivants :
- `id` - Identifiant unique
- `name` - Nom du serveur
- `status` - État (démarré/arrêté)
- `ipAddress` - Adresse IP
- `createdAt` - Date de création

### ⚙️ Services Disponibles

- ✅ Création d'un serveur
- ✅ Listage de tous les serveurs
- ✅ Renommage d'un serveur
- ✅ Consultation du statut
- ✅ Démarrage d'un serveur
- ✅ Arrêt d'un serveur
- ✅ Suppression d'un serveur (uniquement si arrêté)

---

## 🌐 Endpoints de l'API

| Méthode HTTP | Endpoint | Description |
|--------------|----------|-------------|
| `POST` | `/servers` | Créer un nouveau serveur |
| `GET` | `/servers` | Récupérer la liste complète des serveurs |
| `PUT` | `/servers/{id}/rename` | Renommer un serveur existant |
| `GET` | `/servers/{id}/status` | Obtenir le statut d'un serveur |
| `PUT` | `/servers/{id}/start` | Démarrer un serveur |
| `PUT` | `/servers/{id}/stop` | Arrêter un serveur |
| `DELETE` | `/servers/{id}` | Supprimer un serveur (si arrêté) |

---

## 📁 Architecture du Projet

```
src/main/java/com/example/monitoring/
│
├── MonitoringApplication.java          # Point d'entrée Spring Boot
│
├── controller/
│   └── ServerController.java           # Endpoints REST
│
├── dto/
│   ├── CreateServerRequest.java        # Requête de création
│   ├── RenameServerRequest.java        # Requête de renommage
│   └── ServerResponse.java             # Réponse standardisée
│
├── entity/
│   └── ServerEntity.java               # Entité JPA (table servers)
│
├── repository/
│   └── ServerRepository.java           # Interface JPA Repository
│
├── service/
│   ├── ServerService.java              # Interface de service
│   └── impl/
│       └── ServerServiceImpl.java      # Implémentation métier
│
```

### 📝 Explication des Composants

- **Controller** : Gère les requêtes HTTP et délègue au service
- **DTO** : Objets de transfert pour sécuriser les échanges
- **Entity** : Mapping objet-relationnel avec la base de données
- **Repository** : Abstraction d'accès aux données
- **Service** : Logique métier (ex: validation avant suppression)

---

## 🗄️ Configuration Base de Données

**Fichier :** `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Console H2** : `http://localhost:8080/h2-console`

---

## 🚀 Installation et Démarrage

### Prérequis

- Java 17+
- Maven 3.6+
- Git

### Étapes d'Installation

```bash
# 1. Cloner le dépôt
git clone https://github.com/zeini-23025/SUPNUM_TD1_23025.git

# 2. Accéder au répertoire
cd SUPNUM_TD1_23025

# 3. Basculer sur la branche rest
git checkout rest

# 4. Lancer l'application
mvn spring-boot:run
```

### URLs d'Accès

- **API REST** : `http://localhost:8080`
- **Swagger UI** : `http://localhost:8080/swagger-ui.html`
- **Console H2** : `http://localhost:8080/h2-console`

---

## 📚 Documentation Interactive

Swagger fournit une interface interactive pour tester tous les endpoints directement depuis votre navigateur :

👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

---

## 🧪 Exemples d'Utilisation

### Créer un serveur

```bash
curl -X POST http://localhost:8080/servers \
  -H "Content-Type: application/json" \
  -d '{"name":"Server01","ipAddress":"192.168.1.10"}'
```

### Lister tous les serveurs

```bash
curl http://localhost:8080/servers
```

### Démarrer un serveur

```bash
curl -X PUT http://localhost:8080/servers/1/start
```

### Supprimer un serveur

```bash
curl -X DELETE http://localhost:8080/servers/1
```

---

## 🛡️ Gestion des Erreurs

L'API retourne des codes HTTP standards :

- **200 OK** - Opération réussie
- **201 Created** - Ressource créée
- **400 Bad Request** - Données invalides
- **404 Not Found** - Serveur introuvable
- **409 Conflict** - Impossible de supprimer un serveur démarré

---

## 👨‍💻 Auteur

**Étudiant SUPNUM**
Matricule : `23025`

---
